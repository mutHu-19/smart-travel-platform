package com.smart.travel.hotelservice.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "hotels")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Hotel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String location;
    private String hotelType;

    private LocalDate checkInDate;
    private LocalDate checkOutDate;

    private Integer roomsAvailable;

    private BigDecimal pricePerNight;
    private BigDecimal totalPrice;

    private Boolean available;

    @ElementCollection
    private List<String> amenities;

    private Double rating;
}
