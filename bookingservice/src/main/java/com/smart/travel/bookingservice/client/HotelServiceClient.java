package com.smart.travel.bookingservice.client;

import com.smart.travel.bookingservice.dto.ApiResponse;
import com.smart.travel.bookingservice.dto.HotelDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "hotel-service", url = "${hotel.service.base-url}")
public interface HotelServiceClient {
    
    @GetMapping("/api/hotels/{id}")
    ApiResponse<HotelDTO> getHotelById(@PathVariable("id") Long id);
    
    @PostMapping("/api/hotels/{id}/reserve")
    ApiResponse<HotelDTO> reserveRooms(
            @PathVariable("id") Long hotelId,
            @RequestParam("rooms") int rooms);
    
    @GetMapping("/api/hotels/{id}/available")
    ApiResponse<Boolean> checkHotelAvailability(@PathVariable("id") Long hotelId);
}