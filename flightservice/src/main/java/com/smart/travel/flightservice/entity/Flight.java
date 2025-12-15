package com.smart.travel.flightservice.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "flights")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Flight {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String airline;
    
    @Column(name = "flight_number", nullable = false, unique = true)
    private String flightNumber;
    
    @Column(nullable = false)
    private String origin;
    
    @Column(nullable = false)
    private String destination;
    
    @Column(name = "travel_date", nullable = false)
    private LocalDate travelDate;
    
    @Column(name = "seats_available", nullable = false)
    private Integer seatsAvailable;
    
    @Column(nullable = false)
    private Double price;
    
    @Column(nullable = false)
    private Boolean available = true;
}