package com.smart.travel.hotelservice.controller;

import com.smart.travel.hotelservice.dto.*;
import com.smart.travel.hotelservice.service.HotelService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/hotels")
@RequiredArgsConstructor
@Tag(name = "Hotel Service", description = "Hotel Management API for Smart Travel Platform")
public class HotelController {
    
    private final HotelService hotelService;
    
    @GetMapping("/health")
    @Operation(summary = "Health check", description = "Check if hotel service is running")
    public ResponseEntity<ApiResponse<String>> health() {
        return ResponseEntity.ok(
            ApiResponse.success("Hotel Service is UP on port 8083", null)
        );
    }
    
    @GetMapping
    @Operation(summary = "Get all hotels", description = "Retrieve a list of all hotels")
    public ResponseEntity<ApiResponse<List<HotelDTO>>> getAllHotels() {
        List<HotelDTO> hotels = hotelService.getAllHotels();
        String message = hotels.isEmpty() ? "No hotels found" : "Hotels retrieved successfully";
        return ResponseEntity.ok(
            ApiResponse.success(message, hotels)
        );
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "Get hotel by ID", description = "Retrieve a specific hotel by its ID")
    public ResponseEntity<ApiResponse<HotelDTO>> getHotelById(
            @Parameter(description = "ID of the hotel to retrieve") 
            @PathVariable Long id) {
        HotelDTO hotel = hotelService.getHotelById(id);
        return ResponseEntity.ok(
            ApiResponse.success("Hotel retrieved successfully", hotel)
        );
    }
    
    @PostMapping
    @Operation(summary = "Create a new hotel", description = "Add a new hotel to the system")
    public ResponseEntity<ApiResponse<HotelDTO>> createHotel(
            @Valid @RequestBody HotelRequest request) {
        HotelDTO createdHotel = hotelService.createHotel(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Hotel created successfully", createdHotel));
    }
    
    @PutMapping("/{id}")
    @Operation(summary = "Update hotel", description = "Update an existing hotel's information")
    public ResponseEntity<ApiResponse<HotelDTO>> updateHotel(
            @Parameter(description = "ID of the hotel to update") 
            @PathVariable Long id,
            @Valid @RequestBody HotelRequest request) {
        HotelDTO updatedHotel = hotelService.updateHotel(id, request);
        return ResponseEntity.ok(
            ApiResponse.success("Hotel updated successfully", updatedHotel)
        );
    }
    
    @DeleteMapping("/{id}")
    @Operation(summary = "Delete hotel", description = "Remove a hotel from the system")
    public ResponseEntity<ApiResponse<Void>> deleteHotel(
            @Parameter(description = "ID of the hotel to delete") 
            @PathVariable Long id) {
        hotelService.deleteHotel(id);
        return ResponseEntity.ok(
            ApiResponse.success("Hotel deleted successfully", null)
        );
    }
    
    @PostMapping("/availability")
    @Operation(summary = "Check hotel availability", description = "Find available hotels based on criteria")
    public ResponseEntity<ApiResponse<AvailabilityResponse>> checkAvailability(
            @Valid @RequestBody AvailabilityRequest request) {
        AvailabilityResponse response = hotelService.checkAvailability(request);
        return ResponseEntity.ok(
            ApiResponse.success("Availability check completed", response)
        );
    }
    
    @PostMapping("/{id}/reserve")
    @Operation(summary = "Reserve rooms", description = "Reserve a specific number of rooms in a hotel")
    public ResponseEntity<ApiResponse<HotelDTO>> reserveRooms(
            @Parameter(description = "ID of the hotel to reserve rooms in") 
            @PathVariable Long id,
            @Parameter(description = "Number of rooms to reserve") 
            @RequestParam("rooms") int rooms) {
        HotelDTO updatedHotel = hotelService.reserveRooms(id, rooms);
        return ResponseEntity.ok(
            ApiResponse.success("Rooms reserved successfully", updatedHotel)
        );
    }
    
    @GetMapping("/{id}/available")
    @Operation(summary = "Check hotel availability status", description = "Check if a specific hotel is available")
    public ResponseEntity<ApiResponse<Boolean>> isHotelAvailable(
            @Parameter(description = "ID of the hotel to check") 
            @PathVariable Long id) {
        boolean isAvailable = hotelService.isHotelAvailable(id);
        String message = isAvailable ? "Hotel is available" : "Hotel is not available";
        return ResponseEntity.ok(
            ApiResponse.success(message, isAvailable)
        );
    }
    
    @GetMapping("/search")
    @Operation(summary = "Search hotels by name", description = "Search for hotels by name (case-insensitive)")
    public ResponseEntity<ApiResponse<List<HotelDTO>>> searchHotelsByName(
            @Parameter(description = "Name or part of hotel name to search for") 
            @RequestParam("name") String name) {
        List<HotelDTO> hotels = hotelService.searchHotelsByName(name);
        String message = hotels.isEmpty() ? "No hotels found" : "Hotels retrieved successfully";
        return ResponseEntity.ok(
            ApiResponse.success(message, hotels)
        );
    }
    
    @GetMapping("/location/{location}")
    @Operation(summary = "Get hotels by location", description = "Retrieve all available hotels in a specific location")
    public ResponseEntity<ApiResponse<List<HotelDTO>>> getHotelsByLocation(
            @Parameter(description = "Location to search hotels in") 
            @PathVariable String location) {
        List<HotelDTO> hotels = hotelService.getHotelsByLocation(location);
        String message = hotels.isEmpty() ? "No hotels found in " + location : "Hotels retrieved successfully";
        return ResponseEntity.ok(
            ApiResponse.success(message, hotels)
        );
    }
    
    @GetMapping("/test")
    @Operation(summary = "Test endpoint", description = "Simple test endpoint to verify service is working")
    public ResponseEntity<ApiResponse<String>> test() {
        return ResponseEntity.ok(
            ApiResponse.success("Hotel Service is working!", 
                "Time: " + java.time.LocalDateTime.now())
        );
    }
}