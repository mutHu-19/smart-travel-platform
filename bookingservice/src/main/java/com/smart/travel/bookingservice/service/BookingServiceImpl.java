package com.smart.travel.bookingservice.service;

import com.smart.travel.bookingservice.dto.*;
import com.smart.travel.bookingservice.entity.Booking;
import com.smart.travel.bookingservice.entity.BookingStatus;
import com.smart.travel.bookingservice.repository.BookingRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class BookingServiceImpl implements BookingService {
    
    private final BookingRepository bookingRepository;
    
    @Override
    @Transactional
    public BookingResponse createBooking(BookingRequest request) {
        log.info("Creating booking for user: {}", request.getUserId());
        
        try {
            // Create a simple booking
            Booking booking = new Booking();
            booking.setUserId(request.getUserId());
            booking.setFlightId(request.getFlightId());
            booking.setHotelId(request.getHotelId());
            booking.setTravelDate(request.getTravelDate());
            booking.setBookingDate(LocalDate.now());
            booking.setTotalAmount(new BigDecimal("1000.00")); // Default amount
            booking.setStatus(BookingStatus.PENDING);
            booking.setCreatedAt(LocalDateTime.now());
            
            Booking saved = bookingRepository.save(booking);
            
            // Create response
            BookingResponse response = new BookingResponse();
            response.setBookingId(saved.getId());
            response.setStatus(saved.getStatus().name());
            response.setMessage("Booking created successfully");
            response.setTotalPrice(saved.getTotalAmount());
            response.setCreatedAt(saved.getCreatedAt());
            response.setTravelDate(saved.getTravelDate());
            response.setUserId(saved.getUserId());
            response.setFlightId(saved.getFlightId());
            response.setHotelId(saved.getHotelId());
            
            return response;
            
        } catch (Exception e) {
            log.error("Booking creation failed: {}", e.getMessage());
            throw new RuntimeException("Booking creation failed: " + e.getMessage());
        }
    }
    
    @Override
    @Transactional
    public BookingResponse processBooking(BookingRequest request) {
        log.info("=== PROCESSING COMPLETE BOOKING FLOW ===");
        
        try {
            // STEP 1: TEMPORARY - Skip validation for now
            log.info("Step 1: TEMPORARY - Skipping user validation");
            
            // STEP 2: TEMPORARY - Skip flight/hotel checks
            log.info("Step 2: TEMPORARY - Skipping flight/hotel checks");
            
            // STEP 3: Calculate total cost
            BigDecimal flightPrice = new BigDecimal("250.00");
            BigDecimal hotelPrice = new BigDecimal("200.00").multiply(BigDecimal.valueOf(3)); // 3 nights
            BigDecimal totalAmount = flightPrice.add(hotelPrice);
            
            // STEP 4: Create booking as PENDING
            log.info("Step 4: Creating booking as PENDING");
            Booking booking = new Booking();
            booking.setUserId(request.getUserId());
            booking.setFlightId(request.getFlightId());
            booking.setHotelId(request.getHotelId());
            booking.setTravelDate(request.getTravelDate());
            booking.setBookingDate(LocalDate.now());
            booking.setTotalAmount(totalAmount);
            booking.setStatus(BookingStatus.PENDING);
            booking.setCreatedAt(LocalDateTime.now());
            
            Booking savedBooking = bookingRepository.save(booking);
            log.info("Booking created with ID: {}", savedBooking.getId());
            
            // STEP 5: TEMPORARY - Mock payment
            log.info("Step 5: TEMPORARY - Mock payment processing");
            String transactionId = "MOCK_TXN_" + System.currentTimeMillis();
            
            // STEP 6: Update to CONFIRMED
            log.info("Step 6: Updating booking to CONFIRMED");
            savedBooking.setStatus(BookingStatus.CONFIRMED);
            savedBooking.setPaymentTransactionId(transactionId);
            savedBooking.setUpdatedAt(LocalDateTime.now());
            
            Booking confirmedBooking = bookingRepository.save(savedBooking);
            
            // STEP 7: TEMPORARY - Skip notification
            log.info("Step 7: TEMPORARY - Skipping notification");
            
            // STEP 8: Prepare response
            BookingResponse response = new BookingResponse();
            response.setBookingId(confirmedBooking.getId());
            response.setStatus(confirmedBooking.getStatus().name());
            response.setMessage("Booking confirmed successfully!");
            response.setTotalPrice(confirmedBooking.getTotalAmount());
            response.setPaymentTransactionId(confirmedBooking.getPaymentTransactionId());
            response.setCreatedAt(confirmedBooking.getCreatedAt());
            response.setTravelDate(confirmedBooking.getTravelDate());
            response.setUserId(confirmedBooking.getUserId());
            response.setFlightId(confirmedBooking.getFlightId());
            response.setHotelId(confirmedBooking.getHotelId());
            
            log.info("=== BOOKING PROCESSING COMPLETED ===");
            return response;
            
        } catch (Exception e) {
            log.error("Booking processing failed: {}", e.getMessage());
            throw new RuntimeException("Booking processing failed: " + e.getMessage());
        }
    }
    
    @Override
    public BookingDTO getBookingById(Long id) {
        log.info("Getting booking by ID: {}", id);
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found with id: " + id));
        return convertToDTO(booking);
    }
    
    @Override
    public List<BookingDTO> getBookingsByUserId(Long userId) {
        log.info("Getting bookings for user ID: {}", userId);
        return bookingRepository.findByUserId(userId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<BookingDTO> getAllBookings() {
        log.info("Getting all bookings");
        return bookingRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    @Override
    @Transactional
    public BookingDTO cancelBooking(Long bookingId, String reason) {
        log.info("Cancelling booking ID: {}", bookingId);
        
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found with id: " + bookingId));
        
        booking.setStatus(BookingStatus.CANCELLED);
        booking.setCancellationReason(reason);
        booking.setUpdatedAt(LocalDateTime.now());
        
        Booking cancelledBooking = bookingRepository.save(booking);
        log.info("Booking cancelled: {}", bookingId);
        
        return convertToDTO(cancelledBooking);
    }
    
    private BookingDTO convertToDTO(Booking booking) {
        BookingDTO dto = new BookingDTO();
        dto.setId(booking.getId());
        dto.setUserId(booking.getUserId());
        dto.setFlightId(booking.getFlightId());
        dto.setHotelId(booking.getHotelId());
        dto.setStatus(booking.getStatus().name());
        dto.setTotalAmount(booking.getTotalAmount());
        return dto;
    }
}