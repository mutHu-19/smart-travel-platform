package com.smart.travel.notificationservice.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class NotificationDTO {
    private Long id;
    private Long userId;
    private String userEmail;
    private String type;
    private String subject;
    private String message;
    private String status;
    private String errorMessage;
    private LocalDateTime sentAt;
    private LocalDateTime createdAt;
    private Long bookingId;
    private String templateName;
}