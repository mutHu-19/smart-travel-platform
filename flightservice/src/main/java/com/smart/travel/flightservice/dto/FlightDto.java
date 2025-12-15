package com.smart.travel.flightservice.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class FlightDto {
    private Long id;
    private String airline;
    private String flightNumber;
    private String origin;
    private String destination;
    private LocalDate travelDate;
    private Integer seatsAvailable;
    private Double price;
}
