package com.smart.travel.notificationservice.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class NotificationRequest {
    
    @NotNull(message = "User ID is required")
    @Min(value = 1, message = "Invalid user ID")
    private Long userId;
    
    @NotBlank(message = "User email is required")
    @Email(message = "Invalid email format")
    private String userEmail;
    
    @NotBlank(message = "Notification type is required")
    @Pattern(regexp = "EMAIL|SMS|PUSH|WHATSAPP", message = "Type must be EMAIL, SMS, PUSH, or WHATSAPP")
    private String type;
    
    @NotBlank(message = "Subject is required")
    @Size(min = 2, max = 200, message = "Subject must be between 2 and 200 characters")
    private String subject;
    
    @NotBlank(message = "Message is required")
    @Size(min = 5, max = 2000, message = "Message must be between 5 and 2000 characters")
    private String message;
    
    private Long bookingId;
    
    private String templateName;
}