package com.smart.travel.flightservice.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class AvailabilityRequest {
    private String departureCity;
    private String arrivalCity;
    private LocalDate departureDate;
    private LocalDate returnDate;
    private int passengers;

    // Convenience getters for service layer
    public String getOrigin() {
        return departureCity;
    }

    public String getDestination() {
        return arrivalCity;
    }

    public LocalDate getTravelDate() {
        return departureDate;
    }

    public int getSeatsRequested() {
        return passengers;
    }
}
