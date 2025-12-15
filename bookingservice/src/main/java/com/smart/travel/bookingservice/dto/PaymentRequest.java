package com.smart.travel.bookingservice.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class PaymentRequest {
    private Long bookingId;
    private Long userId;
    private BigDecimal amount;
    private String currency;
    private String paymentMethod;
    
    // Default values
    public PaymentRequest() {
        this.currency = "USD";
        this.paymentMethod = "CREDIT_CARD";
    }
}