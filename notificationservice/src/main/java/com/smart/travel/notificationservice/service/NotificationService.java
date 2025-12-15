package com.smart.travel.notificationservice.service;

import com.smart.travel.notificationservice.dto.*;

import java.util.List;

public interface NotificationService {
    
    NotificationResponse sendNotification(NotificationRequest request);
    
    NotificationResponse sendBookingNotification(BookingNotificationRequest request);
    
    NotificationDTO getNotificationById(Long id);
    
    List<NotificationDTO> getNotificationsByUserId(Long userId);
    
    List<NotificationDTO> getNotificationsByBookingId(Long bookingId);
    
    NotificationResponse retryFailedNotification(Long notificationId);
    
    NotificationResponse simulateEmailNotification(NotificationRequest request);
}