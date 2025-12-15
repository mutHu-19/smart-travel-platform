package com.smart.travel.bookingservice.service;

import com.smart.travel.bookingservice.dto.*;

import java.util.List;

public interface BookingService {
    
    BookingResponse createBooking(BookingRequest request);
    
    BookingDTO getBookingById(Long id);
    
    List<BookingDTO> getBookingsByUserId(Long userId);
    
    List<BookingDTO> getAllBookings();
    
    BookingDTO cancelBooking(Long bookingId, String reason);
    
    BookingResponse processBooking(BookingRequest request);
}