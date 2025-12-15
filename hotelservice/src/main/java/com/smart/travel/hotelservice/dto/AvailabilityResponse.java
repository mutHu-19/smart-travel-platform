package com.smart.travel.hotelservice.dto;

import lombok.Data;

import java.util.List;

@Data
public class AvailabilityResponse {

    private boolean available;
    private List<HotelDTO> hotels;
    private int count;
    private String message;
}
