package com.smart.travel.flightservice.service;

import com.smart.travel.flightservice.dto.*;
import com.smart.travel.flightservice.entity.Flight;
import com.smart.travel.flightservice.exception.FlightNotFoundException;
import com.smart.travel.flightservice.repository.FlightRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class FlightService {
    
    private final FlightRepository flightRepository;
    
    // Convert entity to DTO
    private FlightDto convertToDto(Flight flight) {
        FlightDto dto = new FlightDto();
        dto.setId(flight.getId());
        dto.setAirline(flight.getAirline());
        dto.setFlightNumber(flight.getFlightNumber());
        dto.setOrigin(flight.getOrigin());
        dto.setDestination(flight.getDestination());
        dto.setTravelDate(flight.getTravelDate());
        dto.setSeatsAvailable(flight.getSeatsAvailable());
        dto.setPrice(flight.getPrice());
        return dto;
    }
    
    // Convert DTO to entity
    private Flight convertToEntity(FlightRequest request) {
        return Flight.builder()
                .airline(request.getAirline())
                .flightNumber(request.getFlightNumber())
                .origin(request.getOrigin())
                .destination(request.getDestination())
                .travelDate(request.getTravelDate())
                .seatsAvailable(request.getSeatsAvailable())
                .price(request.getPrice())
                .available(true)
                .build();
    }
    
    // Get all flights
    public List<FlightDto> getAllFlights() {
        log.info("Getting all flights");
        return flightRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }
    
    // Get flight by ID
    public FlightDto getFlightById(Long id) {
        log.info("Getting flight with id: {}", id);
        Flight flight = flightRepository.findById(id)
                .orElseThrow(() -> new FlightNotFoundException("Flight not found with id: " + id));
        return convertToDto(flight);
    }
    
    // Create new flight
    @Transactional
    public FlightDto createFlight(FlightRequest request) {
        log.info("Creating flight: {}", request.getFlightNumber());
        
        Flight flight = convertToEntity(request);
        Flight savedFlight = flightRepository.save(flight);
        
        log.info("Flight created with id: {}", savedFlight.getId());
        return convertToDto(savedFlight);
    }
    
    // Update flight
    @Transactional
    public FlightDto updateFlight(Long id, FlightRequest request) {
        log.info("Updating flight with id: {}", id);
        
        Flight flight = flightRepository.findById(id)
                .orElseThrow(() -> new FlightNotFoundException("Flight not found with id: " + id));
        
        flight.setAirline(request.getAirline());
        flight.setFlightNumber(request.getFlightNumber());
        flight.setOrigin(request.getOrigin());
        flight.setDestination(request.getDestination());
        flight.setTravelDate(request.getTravelDate());
        flight.setSeatsAvailable(request.getSeatsAvailable());
        flight.setPrice(request.getPrice());
        
        Flight updatedFlight = flightRepository.save(flight);
        log.info("Flight updated successfully, id: {}", id);
        return convertToDto(updatedFlight);
    }
    
    // Delete flight
    @Transactional
    public void deleteFlight(Long id) {
        log.info("Deleting flight with id: {}", id);
        
        if (!flightRepository.existsById(id)) {
            throw new FlightNotFoundException("Flight not found with id: " + id);
        }
        
        flightRepository.deleteById(id);
        log.info("Flight deleted successfully, id: {}", id);
    }
    
    // Check flight availability
    public AvailabilityResponse checkAvailability(AvailabilityRequest request) {
        log.info("Checking flight availability from {} to {} on {}", 
                request.getOrigin(), request.getDestination(), request.getTravelDate());
        
        List<Flight> flights = flightRepository.findByOriginAndDestinationAndTravelDate(
                request.getOrigin(), 
                request.getDestination(), 
                request.getTravelDate()
        );
        
        List<FlightDto> availableFlights = flights.stream()
                .filter(flight -> flight.getSeatsAvailable() >= request.getSeatsRequested() && flight.getAvailable())
                .map(this::convertToDto)
                .collect(Collectors.toList());
        
        AvailabilityResponse response = new AvailabilityResponse();
        response.setAvailable(!availableFlights.isEmpty());
        response.setFlights(availableFlights);
        response.setMessage(availableFlights.isEmpty() ? 
                "No flights available" : 
                availableFlights.size() + " flight(s) available");
        
        return response;
    }
    
    // Reserve seats
    @Transactional
    public FlightDto reserveSeats(Long flightId, int seats) {
        log.info("Reserving {} seats for flight id: {}", seats, flightId);
        
        Flight flight = flightRepository.findById(flightId)
                .orElseThrow(() -> new FlightNotFoundException("Flight not found with id: " + flightId));
        
        if (!flight.getAvailable()) {
            throw new RuntimeException("Flight is not available");
        }
        
        if (flight.getSeatsAvailable() < seats) {
            throw new RuntimeException("Not enough seats available. Available: " + flight.getSeatsAvailable());
        }
        
        flight.setSeatsAvailable(flight.getSeatsAvailable() - seats);
        Flight updatedFlight = flightRepository.save(flight);
        
        log.info("Successfully reserved {} seats for flight {}. Remaining seats: {}", 
                seats, flightId, updatedFlight.getSeatsAvailable());
        
        return convertToDto(updatedFlight);
    }
    
    // Simple health check
    public boolean isFlightAvailable(Long flightId) {
        return flightRepository.findById(flightId)
                .map(flight -> flight.getAvailable() && flight.getSeatsAvailable() > 0)
                .orElse(false);
    }
}