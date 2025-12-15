package com.smart.travel.bookingservice.service;

import com.smart.travel.bookingservice.dto.UserDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@Slf4j
public class UserServiceClient {
    
    public Mono<UserDTO> getUserById(Long userId) {
        log.info("TEMPORARY: Returning mock user for ID: {}", userId);
        
        UserDTO user = new UserDTO();
        user.setId(userId);
        user.setName("Mock User " + userId);
        user.setEmail("mock" + userId + "@example.com");
        user.setPhone("0770000000");
        user.setActive(true);
        
        return Mono.just(user);
    }
    
    public Mono<Boolean> validateUser(Long userId) {
        log.info("TEMPORARY: Validating user ID: {} - Always true", userId);
        return Mono.just(true);
    }
}