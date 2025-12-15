package com.smart.travel.bookingservice.service;

import com.smart.travel.bookingservice.dto.PaymentRequest;
import com.smart.travel.bookingservice.dto.PaymentResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@Slf4j
public class PaymentServiceClient {
    
    public Mono<PaymentResponse> processPayment(PaymentRequest request) {
        log.info("TEMPORARY: Processing mock payment for booking: {}", request.getBookingId());
        
        PaymentResponse response = new PaymentResponse();
        response.setPaymentId(System.currentTimeMillis());
        response.setBookingId(request.getBookingId());
        response.setStatus("SUCCESS");
        response.setMessage("Mock payment processed");
        response.setAmount(request.getAmount());
        response.setCurrency(request.getCurrency());
        response.setTransactionId("MOCK_TXN_" + System.currentTimeMillis());
        response.setPaymentDate(java.time.LocalDateTime.now());
        
        return Mono.just(response);
    }
}