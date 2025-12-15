package com.smart.travel.notificationservice.service;

import com.smart.travel.notificationservice.dto.*;
import com.smart.travel.notificationservice.entity.Notification;
import com.smart.travel.notificationservice.exception.NotificationNotFoundException;
import com.smart.travel.notificationservice.repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationServiceImpl implements NotificationService {
    
    private final NotificationRepository notificationRepository;
    private final JavaMailSender mailSender;
    
    private NotificationDTO convertToDTO(Notification notification) {
        NotificationDTO dto = new NotificationDTO();
        dto.setId(notification.getId());
        dto.setUserId(notification.getUserId());
        dto.setUserEmail(notification.getUserEmail());
        dto.setType(notification.getType());
        dto.setSubject(notification.getSubject());
        dto.setMessage(notification.getMessage());
        dto.setStatus(notification.getStatus());
        dto.setErrorMessage(notification.getErrorMessage());
        dto.setSentAt(notification.getSentAt());
        dto.setCreatedAt(notification.getCreatedAt());
        dto.setBookingId(notification.getBookingId());
        dto.setTemplateName(notification.getTemplateName());
        return dto;
    }
    
    @Override
    @Transactional
    public NotificationResponse sendNotification(NotificationRequest request) {
        log.info("Sending {} notification to user {}: {}", 
                request.getType(), request.getUserId(), request.getSubject());
        
        // Create notification record
        Notification notification = Notification.builder()
                .userId(request.getUserId())
                .userEmail(request.getUserEmail())
                .type(request.getType())
                .subject(request.getSubject())
                .message(request.getMessage())
                .bookingId(request.getBookingId())
                .templateName(request.getTemplateName())
                .build();
        
        // Save as PENDING first
        Notification savedNotification = notificationRepository.save(notification);
        
        // Send notification based on type
        boolean sentSuccessfully = false;
        String errorMessage = null;
        
        try {
            switch (request.getType().toUpperCase()) {
                case "EMAIL":
                    sentSuccessfully = sendEmailNotification(request);
                    break;
                case "SMS":
                    sentSuccessfully = sendSmsNotification(request);
                    break;
                case "PUSH":
                    sentSuccessfully = sendPushNotification(request);
                    break;
                case "WHATSAPP":
                    sentSuccessfully = sendWhatsAppNotification(request);
                    break;
                default:
                    errorMessage = "Unsupported notification type: " + request.getType();
                    sentSuccessfully = false;
            }
            
            // Update notification status
            savedNotification.setStatus(sentSuccessfully ? "SENT" : "FAILED");
            savedNotification.setErrorMessage(errorMessage);
            savedNotification.setSentAt(LocalDateTime.now());
            
        } catch (Exception e) {
            savedNotification.setStatus("FAILED");
            savedNotification.setErrorMessage(e.getMessage());
            log.error("Failed to send notification: {}", e.getMessage());
        }
        
        Notification updatedNotification = notificationRepository.save(savedNotification);
        
        // Prepare response
        NotificationResponse response = new NotificationResponse();
        response.setNotificationId(updatedNotification.getId());
        response.setStatus(updatedNotification.getStatus());
        response.setMessage(sentSuccessfully ? "Notification sent successfully" : "Failed to send notification");
        response.setSentTo(updatedNotification.getUserEmail());
        response.setType(updatedNotification.getType());
        
        log.info("Notification {} sent with status: {}", 
                updatedNotification.getId(), updatedNotification.getStatus());
        
        return response;
    }
    
    private boolean sendEmailNotification(NotificationRequest request) {
        log.info("Sending email to: {}", request.getUserEmail());
        
        try {
            // For demo, we'll simulate email sending
            // In production, configure actual SMTP settings
            
            // Simulate email sending
            Thread.sleep(500); // Simulate network delay
            
            // If you have actual email configuration, uncomment:
            /*
            SimpleMailMessage mailMessage = new SimpleMailMessage();
            mailMessage.setTo(request.getUserEmail());
            mailMessage.setSubject(request.getSubject());
            mailMessage.setText(request.getMessage());
            mailSender.send(mailMessage);
            */
            
            log.info("Email sent successfully to: {}", request.getUserEmail());
            return true;
            
        } catch (Exception e) {
            log.error("Failed to send email: {}", e.getMessage());
            return false;
        }
    }
    
    private boolean sendSmsNotification(NotificationRequest request) {
        log.info("Sending SMS to user: {}", request.getUserId());
        // Simulate SMS sending
        try {
            Thread.sleep(300);
            return true;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return false;
        }
    }
    
    private boolean sendPushNotification(NotificationRequest request) {
        log.info("Sending push notification to user: {}", request.getUserId());
        // Simulate push notification
        try {
            Thread.sleep(200);
            return true;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return false;
        }
    }
    
    private boolean sendWhatsAppNotification(NotificationRequest request) {
        log.info("Sending WhatsApp message to user: {}", request.getUserId());
        // Simulate WhatsApp message
        try {
            Thread.sleep(400);
            return true;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return false;
        }
    }
    
    @Override
    @Transactional
    public NotificationResponse sendBookingNotification(BookingNotificationRequest request) {
        log.info("Sending booking notification for booking ID: {}", request.getBookingId());
        
        // Create notification request based on booking
        NotificationRequest notificationRequest = new NotificationRequest();
        notificationRequest.setUserId(request.getUserId());
        notificationRequest.setUserEmail(request.getUserEmail());
        notificationRequest.setType("EMAIL");
        notificationRequest.setBookingId(request.getBookingId());
        notificationRequest.setTemplateName("BOOKING_" + request.getBookingStatus());
        
        // Create message based on booking status
        String subject, message;
        
        switch (request.getBookingStatus().toUpperCase()) {
            case "CONFIRMED":
                subject = "Booking Confirmation - Smart Travel";
                message = String.format(
                    "Dear Customer,\n\n" +
                    "Your booking has been confirmed!\n\n" +
                    "Booking ID: %d\n" +
                    "Hotel: %s\n" +
                    "Flight: %s\n" +
                    "Travel Date: %s\n" +
                    "Total Amount: $%.2f\n\n" +
                    "Thank you for choosing Smart Travel!\n" +
                    "Have a wonderful journey!",
                    request.getBookingId(),
                    request.getHotelName() != null ? request.getHotelName() : "N/A",
                    request.getFlightNumber() != null ? request.getFlightNumber() : "N/A",
                    request.getTravelDate(),
                    request.getTotalAmount()
                );
                break;
                
            case "CANCELLED":
                subject = "Booking Cancellation - Smart Travel";
                message = String.format(
                    "Dear Customer,\n\n" +
                    "Your booking has been cancelled.\n\n" +
                    "Booking ID: %d\n" +
                    "If you have any questions, please contact our support.\n\n" +
                    "Thank you,\n" +
                    "Smart Travel Team",
                    request.getBookingId()
                );
                break;
                
            case "PENDING":
                subject = "Booking Pending - Smart Travel";
                message = String.format(
                    "Dear Customer,\n\n" +
                    "Your booking is pending payment.\n\n" +
                    "Booking ID: %d\n" +
                    "Total Amount: $%.2f\n\n" +
                    "Please complete the payment to confirm your booking.\n\n" +
                    "Thank you,\n" +
                    "Smart Travel Team",
                    request.getBookingId(),
                    request.getTotalAmount()
                );
                break;
                
            default:
                subject = "Booking Update - Smart Travel";
                message = String.format(
                    "Dear Customer,\n\n" +
                    "Your booking status has been updated to: %s\n\n" +
                    "Booking ID: %d\n\n" +
                    "Thank you,\n" +
                    "Smart Travel Team",
                    request.getBookingStatus(),
                    request.getBookingId()
                );
        }
        
        notificationRequest.setSubject(subject);
        notificationRequest.setMessage(message);
        
        // Send the notification
        return sendNotification(notificationRequest);
    }
    
    @Override
    public NotificationDTO getNotificationById(Long id) {
        log.info("Getting notification by ID: {}", id);
        Notification notification = notificationRepository.findById(id)
                .orElseThrow(() -> new NotificationNotFoundException("Notification not found with id: " + id));
        return convertToDTO(notification);
    }
    
    @Override
    public List<NotificationDTO> getNotificationsByUserId(Long userId) {
        log.info("Getting notifications for user ID: {}", userId);
        return notificationRepository.findByUserId(userId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<NotificationDTO> getNotificationsByBookingId(Long bookingId) {
        log.info("Getting notifications for booking ID: {}", bookingId);
        return notificationRepository.findByBookingId(bookingId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    @Override
    @Transactional
    public NotificationResponse retryFailedNotification(Long notificationId) {
        log.info("Retrying failed notification ID: {}", notificationId);
        
        Notification notification = notificationRepository.findById(notificationId)
                .orElseThrow(() -> new NotificationNotFoundException("Notification not found with id: " + notificationId));
        
        if (!"FAILED".equals(notification.getStatus())) {
            throw new RuntimeException("Only failed notifications can be retried");
        }
        
        // Create request from existing notification
        NotificationRequest request = new NotificationRequest();
        request.setUserId(notification.getUserId());
        request.setUserEmail(notification.getUserEmail());
        request.setType(notification.getType());
        request.setSubject(notification.getSubject());
        request.setMessage(notification.getMessage());
        request.setBookingId(notification.getBookingId());
        request.setTemplateName(notification.getTemplateName());
        
        // Retry sending
        return sendNotification(request);
    }
    
    @Override
    public NotificationResponse simulateEmailNotification(NotificationRequest request) {
        log.info("Simulating email notification to: {}", request.getUserEmail());
        
        NotificationResponse response = new NotificationResponse();
        response.setNotificationId(999L);
        response.setStatus("SENT");
        response.setMessage("Email simulation successful");
        response.setSentTo(request.getUserEmail());
        response.setType("EMAIL");
        
        return response;
    }
}