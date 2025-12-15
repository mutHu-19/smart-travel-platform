package com.smart.travel.hotelservice.service;

import com.smart.travel.hotelservice.dto.*;

import java.util.List;

public interface HotelService {

    List<HotelDTO> getAllHotels();

    HotelDTO getHotelById(Long id);

    HotelDTO createHotel(HotelRequest request);

    HotelDTO updateHotel(Long id, HotelRequest request);

    void deleteHotel(Long id);

    AvailabilityResponse checkAvailability(AvailabilityRequest request);

    HotelDTO reserveRooms(Long hotelId, int rooms);

    boolean isHotelAvailable(Long hotelId);

    List<HotelDTO> searchHotelsByName(String name);

    List<HotelDTO> getHotelsByLocation(String location);
}
