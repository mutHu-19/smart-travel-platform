package com.smart.travel.hotelservice.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Data
public class HotelRequest {

    private String name;
    private String location;
    private String hotelType;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private Integer roomsAvailable;
    private BigDecimal pricePerNight;
    private List<String> amenities;
    private Double rating;
}
