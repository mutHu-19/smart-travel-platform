package com.smart.travel.flightservice.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class FlightRequest {
    private String airline;
    private String flightNumber;
    private String origin;
    private String destination;
    private LocalDate travelDate;
    private Integer seatsAvailable;
    private Double price;
}