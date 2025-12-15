package com.smart.travel.flightservice.dto;

import lombok.Data;
import java.util.List;

@Data
public class AvailabilityResponse {
    private boolean available;
    private List<FlightDto> flights;
    private String message;
}
