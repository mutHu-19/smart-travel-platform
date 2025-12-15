package com.smart.travel.bookingservice.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class BookingResponse {
    private Long bookingId;
    private String status;
    private String message;
    private BigDecimal totalPrice;
    private String paymentTransactionId;
    private LocalDateTime createdAt;
    private LocalDate travelDate;
    private Long userId;
    private Long flightId;
    private Long hotelId;
}