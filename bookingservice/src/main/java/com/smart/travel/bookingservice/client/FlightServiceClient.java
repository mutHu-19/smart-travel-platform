package com.smart.travel.bookingservice.client;

import com.smart.travel.bookingservice.dto.ApiResponse;
import com.smart.travel.bookingservice.dto.FlightDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "flight-service", url = "${flight.service.base-url}")
public interface FlightServiceClient {
    
    @GetMapping("/api/flights/{id}")
    ApiResponse<FlightDTO> getFlightById(@PathVariable("id") Long id);
    
    @PostMapping("/api/flights/{id}/reserve")
    ApiResponse<FlightDTO> reserveSeat(
            @PathVariable("id") Long flightId,
            @RequestParam("seats") int seats);
    
    @GetMapping("/api/flights/{id}/available")
    ApiResponse<Boolean> checkFlightAvailability(@PathVariable("id") Long flightId);
}