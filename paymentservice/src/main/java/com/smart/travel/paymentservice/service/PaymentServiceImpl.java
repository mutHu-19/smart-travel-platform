package com.smart.travel.paymentservice.service;

import com.smart.travel.paymentservice.dto.*;
import com.smart.travel.paymentservice.entity.Payment;
import com.smart.travel.paymentservice.entity.PaymentStatus;
import com.smart.travel.paymentservice.exception.PaymentNotFoundException;
import com.smart.travel.paymentservice.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentServiceImpl implements PaymentService {
    
    private final PaymentRepository paymentRepository;
    private final BookingServiceClient bookingServiceClient;
    
    private PaymentDTO convertToDTO(Payment payment) {
        PaymentDTO dto = new PaymentDTO();
        dto.setId(payment.getId());
        dto.setBookingId(payment.getBookingId());
        dto.setUserId(payment.getUserId());
        dto.setAmount(payment.getAmount());
        dto.setCurrency(payment.getCurrency());
        dto.setStatus(payment.getStatus().name());
        dto.setPaymentMethod(payment.getPaymentMethod());
        dto.setTransactionId(payment.getTransactionId());
        dto.setPaymentDate(payment.getPaymentDate());
        dto.setFailureReason(payment.getFailureReason());
        dto.setCreatedAt(payment.getCreatedAt());
        return dto;
    }
    
    @Override
    @Transactional
    public PaymentResponse processPayment(PaymentRequest request) {
        log.info("Processing payment for booking ID: {}, user ID: {}", 
                request.getBookingId(), request.getUserId());
        
        // Check if payment already exists for this booking
        if (paymentRepository.existsByBookingIdAndStatus(request.getBookingId(), PaymentStatus.SUCCESS)) {
            throw new RuntimeException("Payment already processed for this booking");
        }
        
        // Simulate payment processing
        boolean paymentSuccess = simulatePaymentGateway(request);
        
        // Create payment record
        Payment payment = Payment.builder()
                .bookingId(request.getBookingId())
                .userId(request.getUserId())
                .amount(request.getAmount())
                .currency(request.getCurrency())
                .paymentMethod(request.getPaymentMethod())
                .transactionId(UUID.randomUUID().toString())
                .status(paymentSuccess ? PaymentStatus.SUCCESS : PaymentStatus.FAILED)
                .failureReason(paymentSuccess ? null : "Payment gateway declined")
                .build();
        
        Payment savedPayment = paymentRepository.save(payment);
        log.info("Payment processed with ID: {}, Status: {}", 
                savedPayment.getId(), savedPayment.getStatus());
        
        // Update booking service via WebClient
        BookingUpdateRequest bookingUpdate = new BookingUpdateRequest();
        bookingUpdate.setBookingId(request.getBookingId());
        bookingUpdate.setPaymentStatus(savedPayment.getStatus().name());
        bookingUpdate.setTransactionId(savedPayment.getTransactionId());
        bookingUpdate.setMessage(paymentSuccess ? "Payment successful" : "Payment failed");
        
        // Async call to booking service
        bookingServiceClient.updateBookingStatus(bookingUpdate)
                .subscribe(response -> log.info("Booking updated: {}", response));
        
        // Prepare response
        PaymentResponse response = new PaymentResponse();
        response.setPaymentId(savedPayment.getId());
        response.setBookingId(savedPayment.getBookingId());
        response.setStatus(savedPayment.getStatus().name());
        response.setMessage(paymentSuccess ? "Payment processed successfully" : "Payment failed");
        response.setAmount(savedPayment.getAmount());
        response.setCurrency(savedPayment.getCurrency());
        response.setTransactionId(savedPayment.getTransactionId());
        response.setPaymentDate(savedPayment.getPaymentDate());
        
        return response;
    }
    
    private boolean simulatePaymentGateway(PaymentRequest request) {
        // Simulate payment gateway response
        
        // Simple validation for demo
        if (request.getCardNumber().endsWith("1111")) {
            return false; // Simulate declined card
        }
        
        if (request.getAmount().compareTo(BigDecimal.valueOf(10000)) > 0) {
            return false; // Simulate amount limit exceeded
        }
        
        // Simulate network delay
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        return true; // Payment successful
    }
    
    @Override
    public PaymentDTO getPaymentById(Long id) {
        log.info("Getting payment by ID: {}", id);
        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new PaymentNotFoundException("Payment not found with id: " + id));
        return convertToDTO(payment);
    }
    
    @Override
    public List<PaymentDTO> getPaymentsByUserId(Long userId) {
        log.info("Getting payments for user ID: {}", userId);
        return paymentRepository.findByUserId(userId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<PaymentDTO> getPaymentsByBookingId(Long bookingId) {
        log.info("Getting payments for booking ID: {}", bookingId);
        return paymentRepository.findByBookingId(bookingId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    @Override
    @Transactional
    public PaymentDTO refundPayment(Long paymentId) {
        log.info("Processing refund for payment ID: {}", paymentId);
        
        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() -> new PaymentNotFoundException("Payment not found with id: " + paymentId));
        
        if (!payment.getStatus().equals(PaymentStatus.SUCCESS)) {
            throw new RuntimeException("Only successful payments can be refunded");
        }
        
        if (payment.getPaymentDate().isBefore(LocalDateTime.now().minusDays(30))) {
            throw new RuntimeException("Refund period expired (30 days)");
        }
        
        // Simulate refund process
        payment.setStatus(PaymentStatus.REFUNDED);
        payment.setUpdatedAt(LocalDateTime.now());
        
        Payment refundedPayment = paymentRepository.save(payment);
        log.info("Payment refunded: {}", paymentId);
        
        return convertToDTO(refundedPayment);
    }
    
    @Override
    public PaymentResponse simulatePayment(PaymentRequest request) {
        log.info("Simulating payment for testing");
        
        PaymentResponse response = new PaymentResponse();
        response.setBookingId(request.getBookingId());
        response.setAmount(request.getAmount());
        response.setCurrency(request.getCurrency());
        
        // Always succeed in simulation mode
        response.setStatus("SUCCESS");
        response.setMessage("Payment simulation successful");
        response.setTransactionId("SIM-" + UUID.randomUUID().toString());
        response.setPaymentDate(LocalDateTime.now());
        
        return response;
    }
}