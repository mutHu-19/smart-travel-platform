package com.smart.travel.bookingservice.dto;

import lombok.Data;

@Data
public class PaymentStatusUpdateRequest {
    private Long bookingId;
    private String paymentStatus;
    private String transactionId;
    private String message;
}