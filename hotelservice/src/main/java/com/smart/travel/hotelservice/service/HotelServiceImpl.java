package com.smart.travel.hotelservice.service;

import com.smart.travel.hotelservice.dto.*;
import com.smart.travel.hotelservice.entity.Hotel;
import com.smart.travel.hotelservice.exception.HotelNotFoundException;
import com.smart.travel.hotelservice.repository.HotelRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class HotelServiceImpl implements HotelService {
    
    private final HotelRepository hotelRepository;
    
    // Convert Entity to DTO
    private HotelDTO convertToDTO(Hotel hotel) {
        HotelDTO dto = new HotelDTO();
        dto.setId(hotel.getId());
        dto.setName(hotel.getName());
        dto.setLocation(hotel.getLocation());
        dto.setHotelType(hotel.getHotelType());
        dto.setCheckInDate(hotel.getCheckInDate());
        dto.setCheckOutDate(hotel.getCheckOutDate());
        dto.setRoomsAvailable(hotel.getRoomsAvailable());
        dto.setPricePerNight(hotel.getPricePerNight());
        dto.setTotalPrice(hotel.getTotalPrice());
        dto.setAvailable(hotel.getAvailable());
        dto.setAmenities(hotel.getAmenities());
        dto.setRating(hotel.getRating());
        return dto;
    }
    
    // Convert Request to Entity
    private Hotel convertToEntity(HotelRequest request) {
        return Hotel.builder()
                .name(request.getName())
                .location(request.getLocation())
                .hotelType(request.getHotelType())
                .checkInDate(request.getCheckInDate())
                .checkOutDate(request.getCheckOutDate())
                .roomsAvailable(request.getRoomsAvailable())
                .pricePerNight(request.getPricePerNight())
                .available(true)
                .amenities(request.getAmenities())
                .rating(request.getRating())
                .build();
    }
    
    @Override
    public List<HotelDTO> getAllHotels() {
        log.info("Getting all hotels");
        return hotelRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    @Override
    public HotelDTO getHotelById(Long id) {
        log.info("Getting hotel with id: {}", id);
        Hotel hotel = hotelRepository.findById(id)
                .orElseThrow(() -> new HotelNotFoundException("Hotel not found with id: " + id));
        return convertToDTO(hotel);
    }
    
    @Override
    @Transactional
    public HotelDTO createHotel(HotelRequest request) {
        log.info("Creating hotel: {}", request.getName());
        
        // Validate dates
        if (request.getCheckOutDate().isBefore(request.getCheckInDate()) || 
            request.getCheckOutDate().isEqual(request.getCheckInDate())) {
            throw new IllegalArgumentException("Check-out date must be after check-in date");
        }
        
        Hotel hotel = convertToEntity(request);
        Hotel savedHotel = hotelRepository.save(hotel);
        
        log.info("Hotel created with id: {}", savedHotel.getId());
        return convertToDTO(savedHotel);
    }
    
    @Override
    @Transactional
    public HotelDTO updateHotel(Long id, HotelRequest request) {
        log.info("Updating hotel with id: {}", id);
        
        Hotel hotel = hotelRepository.findById(id)
                .orElseThrow(() -> new HotelNotFoundException("Hotel not found with id: " + id));
        
        // Validate dates
        if (request.getCheckOutDate().isBefore(request.getCheckInDate()) || 
            request.getCheckOutDate().isEqual(request.getCheckInDate())) {
            throw new IllegalArgumentException("Check-out date must be after check-in date");
        }
        
        hotel.setName(request.getName());
        hotel.setLocation(request.getLocation());
        hotel.setHotelType(request.getHotelType());
        hotel.setCheckInDate(request.getCheckInDate());
        hotel.setCheckOutDate(request.getCheckOutDate());
        hotel.setRoomsAvailable(request.getRoomsAvailable());
        hotel.setPricePerNight(request.getPricePerNight());
        hotel.setAmenities(request.getAmenities());
        hotel.setRating(request.getRating());
        
        Hotel updatedHotel = hotelRepository.save(hotel);
        log.info("Hotel updated successfully, id: {}", id);
        return convertToDTO(updatedHotel);
    }
    
    @Override
    @Transactional
    public void deleteHotel(Long id) {
        log.info("Deleting hotel with id: {}", id);
        
        if (!hotelRepository.existsById(id)) {
            throw new HotelNotFoundException("Hotel not found with id: " + id);
        }
        
        hotelRepository.deleteById(id);
        log.info("Hotel deleted successfully, id: {}", id);
    }
    
   @Override
public AvailabilityResponse checkAvailability(AvailabilityRequest request) {
    log.info("Checking hotel availability in {} from {} to {} for {} rooms",
            request.getLocation(),
            request.getCheckInDate(),
            request.getCheckOutDate(),
            request.getRooms());

    // Validate dates
    if (request.getCheckOutDate().isBefore(request.getCheckInDate()) ||
        request.getCheckOutDate().isEqual(request.getCheckInDate())) {
        throw new IllegalArgumentException("Check-out date must be after check-in date");
    }

    BigDecimal maxPrice = request.getMaxPricePerNight() != null
            ? request.getMaxPricePerNight()
            : BigDecimal.valueOf(10000);

    List<Hotel> availableHotels =
            hotelRepository.findAvailableHotelsWithFilters(
                    request.getLocation(),
                    request.getRooms(),
                    maxPrice,
                    request.getHotelType()
            );

    List<HotelDTO> hotelDTOs = availableHotels.stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());

    AvailabilityResponse response = new AvailabilityResponse();
    response.setAvailable(!hotelDTOs.isEmpty());
    response.setHotels(hotelDTOs);
    response.setCount(hotelDTOs.size());
    response.setMessage(
            hotelDTOs.isEmpty()
                    ? "No hotels available matching your criteria"
                    : "Found " + hotelDTOs.size() + " hotel(s) available"
    );

    return response;
}

    
    @Override
    @Transactional
    public HotelDTO reserveRooms(Long hotelId, int rooms) {
        log.info("Reserving {} rooms for hotel id: {}", rooms, hotelId);
        
        Hotel hotel = hotelRepository.findById(hotelId)
                .orElseThrow(() -> new HotelNotFoundException("Hotel not found with id: " + hotelId));
        
        if (!hotel.getAvailable()) {
            throw new RuntimeException("Hotel is not available for booking");
        }
        
        if (hotel.getRoomsAvailable() < rooms) {
            throw new RuntimeException("Not enough rooms available. Available: " + hotel.getRoomsAvailable());
        }
        
        // Check if dates are valid (not in the past)
        if (hotel.getCheckInDate().isBefore(LocalDate.now())) {
            throw new RuntimeException("Cannot book hotel with past check-in date");
        }
        
        hotel.setRoomsAvailable(hotel.getRoomsAvailable() - rooms);
        
        // If no rooms left, mark as unavailable
        if (hotel.getRoomsAvailable() == 0) {
            hotel.setAvailable(false);
        }
        
        Hotel updatedHotel = hotelRepository.save(hotel);
        
        log.info("Successfully reserved {} rooms for hotel {}. Remaining rooms: {}", 
                rooms, hotelId, updatedHotel.getRoomsAvailable());
        
        return convertToDTO(updatedHotel);
    }
    
    @Override
    public boolean isHotelAvailable(Long hotelId) {
        return hotelRepository.existsByIdAndAvailableTrue(hotelId);
    }
    
    @Override
    public List<HotelDTO> searchHotelsByName(String name) {
        log.info("Searching hotels by name: {}", name);
        return hotelRepository.findByNameContainingIgnoreCase(name).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<HotelDTO> getHotelsByLocation(String location) {
        log.info("Getting hotels by location: {}", location);
        return hotelRepository.findByLocationAndAvailableTrue(location).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
}