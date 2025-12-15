package com.smart.travel.notificationservice.dto;

import lombok.Data;

@Data
public class NotificationResponse {
    private Long notificationId;
    private String status;
    private String message;
    private String sentTo;
    private String type;
}