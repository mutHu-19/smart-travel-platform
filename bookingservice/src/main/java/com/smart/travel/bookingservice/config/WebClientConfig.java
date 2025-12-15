package com.smart.travel.bookingservice.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {
    
    @Value("${user.service.base-url}")
    private String userServiceBaseUrl;
    
    @Value("${notification.service.base-url}")
    private String notificationServiceBaseUrl;
    
    @Value("${payment.service.base-url}")
    private String paymentServiceBaseUrl;
    
    @Bean
    public WebClient userServiceWebClient(WebClient.Builder webClientBuilder) {
        return webClientBuilder
                .baseUrl(userServiceBaseUrl)
                .defaultHeader("Content-Type", "application/json")
                .build();
    }
    
    @Bean
    public WebClient notificationServiceWebClient(WebClient.Builder webClientBuilder) {
        return webClientBuilder
                .baseUrl(notificationServiceBaseUrl)
                .defaultHeader("Content-Type", "application/json")
                .build();
    }
    
    @Bean
    public WebClient paymentServiceWebClient(WebClient.Builder webClientBuilder) {
        return webClientBuilder
                .baseUrl(paymentServiceBaseUrl)
                .defaultHeader("Content-Type", "application/json")
                .build();
    }
}