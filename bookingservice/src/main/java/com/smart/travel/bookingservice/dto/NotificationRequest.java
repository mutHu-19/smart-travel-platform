package com.smart.travel.bookingservice.dto;

import lombok.Data;

@Data
public class NotificationRequest {
    private Long bookingId;
    private Long userId;
    private String userEmail;
    private String bookingStatus;
    private Double totalAmount;
    private String hotelName;
    private String flightNumber;
    private String travelDate;
}