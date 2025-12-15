package com.smart.travel.hotelservice.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class AvailabilityRequest {

    private String location;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private int rooms;
    private BigDecimal maxPricePerNight;
    private String hotelType;
}
