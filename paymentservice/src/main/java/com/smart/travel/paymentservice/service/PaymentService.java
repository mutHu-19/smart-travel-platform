package com.smart.travel.paymentservice.service;

import com.smart.travel.paymentservice.dto.*;

import java.util.List;

public interface PaymentService {
    
    PaymentResponse processPayment(PaymentRequest request);
    
    PaymentDTO getPaymentById(Long id);
    
    List<PaymentDTO> getPaymentsByUserId(Long userId);
    
    List<PaymentDTO> getPaymentsByBookingId(Long bookingId);
    
    PaymentDTO refundPayment(Long paymentId);
    
    PaymentResponse simulatePayment(PaymentRequest request);
}