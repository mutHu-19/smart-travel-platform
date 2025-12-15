package com.smart.travel.userservice.service;

import com.smart.travel.userservice.dto.UserDTO;
import com.smart.travel.userservice.dto.UserRequest;
import com.smart.travel.userservice.entity.User;
import com.smart.travel.userservice.exception.UserNotFoundException;
import com.smart.travel.userservice.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserService {
    
    private final UserRepository userRepository;
    
    public UserDTO getUserById(Long id) {
        log.info("Getting user with id: {}", id);
        User user = userRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("User not found with id: {}", id);
                    return new UserNotFoundException("User not found with id: " + id);
                });
        return convertToDTO(user);
    }
    
    public List<UserDTO> getAllUsers() {
        log.info("Getting all users");
        List<User> users = userRepository.findAll();
        log.info("Found {} users", users.size());
        return users.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public UserDTO createUser(UserRequest request) {
        log.info("Creating user: {}", request.getEmail());
        
        // Check if email already exists
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("User with email " + request.getEmail() + " already exists");
        }
        
        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPhone(request.getPhone());
        user.setIsActive(true);
        
        User savedUser = userRepository.save(user);
        log.info("User created with id: {}", savedUser.getId());
        return convertToDTO(savedUser);
    }
    
    public UserDTO updateUser(Long id, UserRequest request) {
        log.info("Updating user with id: {}", id);
        User user = userRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("User not found for update, id: {}", id);
                    return new UserNotFoundException("User not found with id: " + id);
                });
        
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPhone(request.getPhone());
        
        User updatedUser = userRepository.save(user);
        log.info("User updated successfully, id: {}", id);
        return convertToDTO(updatedUser);
    }
    
    public void deleteUser(Long id) {
        log.info("Deleting user with id: {}", id);
        if (!userRepository.existsById(id)) {
            log.warn("User not found for deletion, id: {}", id);
            throw new UserNotFoundException("User not found with id: " + id);
        }
        userRepository.deleteById(id);
        log.info("User deleted successfully, id: {}", id);
    }
    
    public boolean existsById(Long id) {
        boolean exists = userRepository.existsById(id);
        log.info("Checking if user exists, id: {} - result: {}", id, exists);
        return exists;
    }
    
    private UserDTO convertToDTO(User user) {
        UserDTO dto = new UserDTO();
        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        dto.setPhone(user.getPhone());
        dto.setIsActive(user.getIsActive());
        return dto;
    }
}