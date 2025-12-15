package com.smart.travel.bookingservice.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class PaymentResponse {
    private Long paymentId;
    private Long bookingId;
    private String status;
    private String message;
    private BigDecimal amount;
    private String currency;
    private String transactionId;
    private LocalDateTime paymentDate;
}