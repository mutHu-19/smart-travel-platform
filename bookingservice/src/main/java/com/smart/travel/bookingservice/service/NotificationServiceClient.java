package com.smart.travel.bookingservice.service;

import com.smart.travel.bookingservice.dto.NotificationRequest;
import com.smart.travel.bookingservice.dto.NotificationResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@Slf4j
public class NotificationServiceClient {
    
    public Mono<NotificationResponse> sendBookingNotification(NotificationRequest request) {
        log.info("TEMPORARY: Sending mock notification for booking: {}", request.getBookingId());
        
        NotificationResponse response = new NotificationResponse();
        response.setNotificationId(System.currentTimeMillis());
        response.setStatus("SENT");
        response.setMessage("Mock notification sent");
        response.setSentTo(request.getUserEmail());
        response.setType("BOOKING_CONFIRMATION");
        
        return Mono.just(response);
    }
}