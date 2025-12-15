package com.smart.travel.notificationservice.controller;

import com.smart.travel.notificationservice.dto.*;
import com.smart.travel.notificationservice.service.NotificationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
@Tag(name = "Notification Service", description = "Notification Management API for Smart Travel Platform")
public class NotificationController {
    
    private final NotificationService notificationService;
    
    @GetMapping("/health")
    @Operation(summary = "Health check", description = "Check if notification service is running")
    public ResponseEntity<ApiResponse<String>> health() {
        return ResponseEntity.ok(
            ApiResponse.success("Notification Service is UP on port 8085", null)
        );
    }
    
    @PostMapping("/send")
    @Operation(summary = "Send notification", description = "Send a notification to user")
    public ResponseEntity<ApiResponse<NotificationResponse>> sendNotification(
            @Valid @RequestBody NotificationRequest request) {
        NotificationResponse response = notificationService.sendNotification(request);
        return ResponseEntity.ok(
            ApiResponse.success("Notification sent", response)
        );
    }
    
    @PostMapping("/booking")
    @Operation(summary = "Send booking notification", description = "Send booking-related notification")
    public ResponseEntity<ApiResponse<NotificationResponse>> sendBookingNotification(
            @Valid @RequestBody BookingNotificationRequest request) {
        NotificationResponse response = notificationService.sendBookingNotification(request);
        return ResponseEntity.ok(
            ApiResponse.success("Booking notification sent", response)
        );
    }
    
    @PostMapping("/simulate")
    @Operation(summary = "Simulate email", description = "Simulate email notification (always succeeds)")
    public ResponseEntity<ApiResponse<NotificationResponse>> simulateEmail(
            @Valid @RequestBody NotificationRequest request) {
        NotificationResponse response = notificationService.simulateEmailNotification(request);
        return ResponseEntity.ok(
            ApiResponse.success("Email simulation completed", response)
        );
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "Get notification by ID", description = "Retrieve notification by ID")
    public ResponseEntity<ApiResponse<NotificationDTO>> getNotificationById(
            @Parameter(description = "ID of the notification") 
            @PathVariable Long id) {
        NotificationDTO notification = notificationService.getNotificationById(id);
        return ResponseEntity.ok(
            ApiResponse.success("Notification retrieved", notification)
        );
    }
    
    @GetMapping("/user/{userId}")
    @Operation(summary = "Get notifications by user", description = "Get all notifications for a user")
    public ResponseEntity<ApiResponse<List<NotificationDTO>>> getNotificationsByUserId(
            @Parameter(description = "User ID") 
            @PathVariable Long userId) {
        List<NotificationDTO> notifications = notificationService.getNotificationsByUserId(userId);
        return ResponseEntity.ok(
            ApiResponse.success("Notifications retrieved", notifications)
        );
    }
    
    @GetMapping("/booking/{bookingId}")
    @Operation(summary = "Get notifications by booking", description = "Get all notifications for a booking")
    public ResponseEntity<ApiResponse<List<NotificationDTO>>> getNotificationsByBookingId(
            @Parameter(description = "Booking ID") 
            @PathVariable Long bookingId) {
        List<NotificationDTO> notifications = notificationService.getNotificationsByBookingId(bookingId);
        return ResponseEntity.ok(
            ApiResponse.success("Notifications retrieved", notifications)
        );
    }
    
    @PostMapping("/{id}/retry")
    @Operation(summary = "Retry failed notification", description = "Retry a failed notification")
    public ResponseEntity<ApiResponse<NotificationResponse>> retryNotification(
            @Parameter(description = "ID of the failed notification") 
            @PathVariable Long id) {
        NotificationResponse response = notificationService.retryFailedNotification(id);
        return ResponseEntity.ok(
            ApiResponse.success("Notification retry initiated", response)
        );
    }
    
    @GetMapping("/test")
    @Operation(summary = "Test endpoint", description = "Simple test endpoint")
    public ResponseEntity<ApiResponse<String>> test() {
        return ResponseEntity.ok(
            ApiResponse.success("Notification Service is working!", 
                "Time: " + java.time.LocalDateTime.now())
        );
    }
}