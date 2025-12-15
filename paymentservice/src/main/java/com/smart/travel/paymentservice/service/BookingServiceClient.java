package com.smart.travel.paymentservice.service;

import com.smart.travel.paymentservice.dto.BookingUpdateRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
@Slf4j
public class BookingServiceClient {
    
    private final WebClient bookingServiceWebClient;
    
    public Mono<String> updateBookingStatus(BookingUpdateRequest request) {
        log.info("Updating booking status for booking ID: {}", request.getBookingId());
        
        return bookingServiceWebClient
                .put()
                .uri("/api/bookings/{id}/payment-status", request.getBookingId())
                .bodyValue(request)
                .retrieve()
                .bodyToMono(String.class)
                .doOnSuccess(response -> log.info("Booking status updated successfully: {}", response))
                .doOnError(error -> log.error("Failed to update booking status: {}", error.getMessage()));
    }
}