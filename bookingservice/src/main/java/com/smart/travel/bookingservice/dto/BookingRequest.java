package com.smart.travel.bookingservice.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class BookingRequest {
    private Long userId;
    private Long flightId;
    private Long hotelId;
    private LocalDate travelDate;
}