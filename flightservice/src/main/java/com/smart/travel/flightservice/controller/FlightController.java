package com.smart.travel.flightservice.controller;

import com.smart.travel.flightservice.dto.*;
import com.smart.travel.flightservice.service.FlightService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/flights")
@RequiredArgsConstructor
public class FlightController {
    
    private final FlightService flightService;
    
    @GetMapping
    public ResponseEntity<List<FlightDto>> getAllFlights() {
        List<FlightDto> flights = flightService.getAllFlights();
        return ResponseEntity.ok(flights);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<FlightDto> getFlightById(@PathVariable Long id) {
        FlightDto flight = flightService.getFlightById(id);
        return ResponseEntity.ok(flight);
    }
    
    @PostMapping
    public ResponseEntity<FlightDto> createFlight(@RequestBody FlightRequest request) {
        FlightDto createdFlight = flightService.createFlight(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdFlight);
    }
    
    @PostMapping("/availability")
    public ResponseEntity<AvailabilityResponse> checkAvailability(@RequestBody AvailabilityRequest request) {
        AvailabilityResponse response = flightService.checkAvailability(request);
        return ResponseEntity.ok(response);
    }
    
    @PostMapping("/{id}/reserve")
    public ResponseEntity<FlightDto> reserveSeats(
            @PathVariable Long id,
            @RequestParam("seats") int seats) {
        FlightDto updatedFlight = flightService.reserveSeats(id, seats);
        return ResponseEntity.ok(updatedFlight);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<FlightDto> updateFlight(
            @PathVariable Long id,
            @RequestBody FlightRequest request) {
        FlightDto updatedFlight = flightService.updateFlight(id, request);
        return ResponseEntity.ok(updatedFlight);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFlight(@PathVariable Long id) {
        flightService.deleteFlight(id);
        return ResponseEntity.noContent().build();
    }
    
    // For Booking Service to check availability
    @GetMapping("/{id}/available")
    public ResponseEntity<Boolean> isFlightAvailable(@PathVariable Long id) {
        boolean isAvailable = flightService.isFlightAvailable(id);
        return ResponseEntity.ok(isAvailable);
    }
    
    // Health check endpoint
    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Flight Service is UP on port 8082");
    }
}