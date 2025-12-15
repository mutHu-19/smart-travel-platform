package com.smart.travel.paymentservice.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {
    
    @Value("${booking.service.base-url}")
    private String bookingServiceBaseUrl;
    
    @Bean
    public WebClient bookingServiceWebClient(WebClient.Builder webClientBuilder) {
        return webClientBuilder
                .baseUrl(bookingServiceBaseUrl)
                .defaultHeader("Content-Type", "application/json")
                .build();
    }
}