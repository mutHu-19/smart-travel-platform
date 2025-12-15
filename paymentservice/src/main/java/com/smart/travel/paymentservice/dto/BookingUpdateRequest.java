package com.smart.travel.paymentservice.dto;

import lombok.Data;

@Data
public class BookingUpdateRequest {
    private Long bookingId;
    private String paymentStatus;
    private String transactionId;
    private String message;
}