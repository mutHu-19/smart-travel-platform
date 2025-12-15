package com.smart.travel.paymentservice.controller;

import com.smart.travel.paymentservice.dto.*;
import com.smart.travel.paymentservice.service.PaymentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
@Tag(name = "Payment Service", description = "Payment Management API for Smart Travel Platform")
public class PaymentController {
    
    private final PaymentService paymentService;
    
    @GetMapping("/health")
    @Operation(summary = "Health check", description = "Check if payment service is running")
    public ResponseEntity<ApiResponse<String>> health() {
        return ResponseEntity.ok(
            ApiResponse.success("Payment Service is UP on port 8084", null)
        );
    }
    
    @PostMapping("/process")
    @Operation(summary = "Process payment", description = "Process a payment for a booking")
    public ResponseEntity<ApiResponse<PaymentResponse>> processPayment(
            @Valid @RequestBody PaymentRequest request) {
        PaymentResponse response = paymentService.processPayment(request);
        return ResponseEntity.ok(
            ApiResponse.success("Payment processed", response)
        );
    }
    
    @PostMapping("/simulate")
    @Operation(summary = "Simulate payment", description = "Simulate payment for testing (always succeeds)")
    public ResponseEntity<ApiResponse<PaymentResponse>> simulatePayment(
            @Valid @RequestBody PaymentRequest request) {
        PaymentResponse response = paymentService.simulatePayment(request);
        return ResponseEntity.ok(
            ApiResponse.success("Payment simulation completed", response)
        );
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "Get payment by ID", description = "Retrieve payment details by payment ID")
    public ResponseEntity<ApiResponse<PaymentDTO>> getPaymentById(
            @Parameter(description = "ID of the payment to retrieve") 
            @PathVariable Long id) {
        PaymentDTO payment = paymentService.getPaymentById(id);
        return ResponseEntity.ok(
            ApiResponse.success("Payment retrieved successfully", payment)
        );
    }
    
    @GetMapping("/user/{userId}")
    @Operation(summary = "Get payments by user ID", description = "Retrieve all payments for a user")
    public ResponseEntity<ApiResponse<List<PaymentDTO>>> getPaymentsByUserId(
            @Parameter(description = "User ID to get payments for") 
            @PathVariable Long userId) {
        List<PaymentDTO> payments = paymentService.getPaymentsByUserId(userId);
        return ResponseEntity.ok(
            ApiResponse.success("Payments retrieved successfully", payments)
        );
    }
    
    @GetMapping("/booking/{bookingId}")
    @Operation(summary = "Get payments by booking ID", description = "Retrieve all payments for a booking")
    public ResponseEntity<ApiResponse<List<PaymentDTO>>> getPaymentsByBookingId(
            @Parameter(description = "Booking ID to get payments for") 
            @PathVariable Long bookingId) {
        List<PaymentDTO> payments = paymentService.getPaymentsByBookingId(bookingId);
        return ResponseEntity.ok(
            ApiResponse.success("Payments retrieved successfully", payments)
        );
    }
    
    @PostMapping("/{id}/refund")
    @Operation(summary = "Refund payment", description = "Process a refund for a payment")
    public ResponseEntity<ApiResponse<PaymentDTO>> refundPayment(
            @Parameter(description = "ID of the payment to refund") 
            @PathVariable Long id) {
        PaymentDTO refundedPayment = paymentService.refundPayment(id);
        return ResponseEntity.ok(
            ApiResponse.success("Payment refunded successfully", refundedPayment)
        );
    }
    
    @GetMapping("/test")
    @Operation(summary = "Test endpoint", description = "Simple test endpoint")
    public ResponseEntity<ApiResponse<String>> test() {
        return ResponseEntity.ok(
            ApiResponse.success("Payment Service is working!", 
                "Time: " + java.time.LocalDateTime.now())
        );
    }
}