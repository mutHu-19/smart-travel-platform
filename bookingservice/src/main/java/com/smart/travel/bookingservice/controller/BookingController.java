package com.smart.travel.bookingservice.controller;

import com.smart.travel.bookingservice.dto.*;
import com.smart.travel.bookingservice.service.BookingService;
import com.smart.travel.bookingservice.entity.BookingStatus;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
@Tag(name = "Booking Service", description = "Booking Orchestration API for Smart Travel Platform")
public class BookingController {
    
    private final BookingService bookingService;
    
    @GetMapping("/health")
    @Operation(summary = "Health check", description = "Check if booking service is running")
    public ResponseEntity<ApiResponse<String>> health() {
        return ResponseEntity.ok(
            ApiResponse.success("Booking Service is UP on port 8086", null)
        );
    }
    
    @PostMapping("/create")
    @Operation(summary = "Create booking", description = "Create a new booking (manual process)")
    public ResponseEntity<ApiResponse<BookingResponse>> createBooking(
            @Valid @RequestBody BookingRequest request) {
        BookingResponse response = bookingService.createBooking(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Booking created successfully", response));
    }
    
    @PostMapping("/process")
    @Operation(summary = "Process booking", description = "Complete booking flow with all services")
    public ResponseEntity<ApiResponse<BookingResponse>> processBooking(
            @Valid @RequestBody BookingRequest request) {
        BookingResponse response = bookingService.processBooking(request);
        return ResponseEntity.ok(
            ApiResponse.success("Booking processed successfully", response)
        );
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "Get booking by ID", description = "Retrieve booking details by ID")
    public ResponseEntity<ApiResponse<BookingDTO>> getBookingById(
            @Parameter(description = "ID of the booking") 
            @PathVariable Long id) {
        BookingDTO booking = bookingService.getBookingById(id);
        return ResponseEntity.ok(
            ApiResponse.success("Booking retrieved successfully", booking)
        );
    }
    
    @GetMapping("/user/{userId}")
    @Operation(summary = "Get bookings by user", description = "Get all bookings for a user")
    public ResponseEntity<ApiResponse<List<BookingDTO>>> getBookingsByUserId(
            @Parameter(description = "User ID") 
            @PathVariable Long userId) {
        List<BookingDTO> bookings = bookingService.getBookingsByUserId(userId);
        return ResponseEntity.ok(
            ApiResponse.success("Bookings retrieved successfully", bookings)
        );
    }
    
    @GetMapping
    @Operation(summary = "Get all bookings", description = "Get all bookings in the system")
    public ResponseEntity<ApiResponse<List<BookingDTO>>> getAllBookings() {
        List<BookingDTO> bookings = bookingService.getAllBookings();
        return ResponseEntity.ok(
            ApiResponse.success("Bookings retrieved successfully", bookings)
        );
    }
    
    @PostMapping("/{id}/cancel")
    @Operation(summary = "Cancel booking", description = "Cancel an existing booking")
    public ResponseEntity<ApiResponse<BookingDTO>> cancelBooking(
            @Parameter(description = "ID of the booking to cancel") 
            @PathVariable Long id,
            @Parameter(description = "Reason for cancellation") 
            @RequestParam String reason) {
        BookingDTO cancelledBooking = bookingService.cancelBooking(id, reason);
        return ResponseEntity.ok(
            ApiResponse.success("Booking cancelled successfully", cancelledBooking)
        );
    }
    
    @PutMapping("/{id}/payment-status")
    @Operation(summary = "Update payment status", description = "Update booking payment status (called by Payment Service)")
    public ResponseEntity<ApiResponse<String>> updatePaymentStatus(
            @PathVariable Long id,
            @RequestBody PaymentStatusUpdateRequest request) {
        // This endpoint is called by Payment Service via WebClient
        // In a real implementation, you would update the booking status here
        return ResponseEntity.ok(
            ApiResponse.success("Payment status updated for booking " + id, null)
        );
    }
    
    @GetMapping("/test")
    @Operation(summary = "Test endpoint", description = "Simple test endpoint")
    public ResponseEntity<ApiResponse<String>> test() {
        return ResponseEntity.ok(
            ApiResponse.success("Booking Service is working!", 
                "Time: " + java.time.LocalDateTime.now())
        );
    }
}