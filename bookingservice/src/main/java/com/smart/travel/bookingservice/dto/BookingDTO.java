package com.smart.travel.bookingservice.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class BookingDTO {
    private Long id;
    private Long userId;
    private Long flightId;
    private Long hotelId;
    private String status;
    private BigDecimal totalAmount;
}