package com.smart.travel.userservice.controller;

import com.smart.travel.userservice.dto.ApiResponse;
import com.smart.travel.userservice.dto.UserDTO;
import com.smart.travel.userservice.dto.UserRequest;
import com.smart.travel.userservice.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {
    
    private final UserService userService;
    
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<UserDTO>> getUser(@PathVariable Long id) {
        UserDTO user = userService.getUserById(id);
        return ResponseEntity.ok(
            ApiResponse.success("User retrieved successfully", user)
        );
    }
    
    @GetMapping
    public ResponseEntity<ApiResponse<List<UserDTO>>> getAllUsers() {
        List<UserDTO> users = userService.getAllUsers();
        String message = users.isEmpty() ? "No users found" : "Users retrieved successfully";
        return ResponseEntity.ok(
            ApiResponse.success(message, users)
        );
    }
    
    @PostMapping
    public ResponseEntity<ApiResponse<UserDTO>> createUser(@RequestBody UserRequest request) {
        UserDTO createdUser = userService.createUser(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("User created successfully", createdUser));
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<UserDTO>> updateUser(@PathVariable Long id, 
                                                           @RequestBody UserRequest request) {
        UserDTO updatedUser = userService.updateUser(id, request);
        return ResponseEntity.ok(
            ApiResponse.success("User updated successfully", updatedUser)
        );
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.ok(
            ApiResponse.success("User deleted successfully", null)
        );
    }
    
    // Health check for other services
    @GetMapping("/health")
    public ResponseEntity<ApiResponse<String>> health() {
        return ResponseEntity.ok(
            ApiResponse.success("User Service is UP", null)
        );
    }
    
    // For Booking Service validation
    @GetMapping("/validate/{id}")
    public ResponseEntity<ApiResponse<Boolean>> validateUser(@PathVariable Long id) {
        boolean exists = userService.existsById(id);
        String message = exists ? "User exists" : "User not found";
        return ResponseEntity.ok(
            ApiResponse.success(message, exists)
        );
    }
    
    // Test endpoint
    @GetMapping("/test")
    public ResponseEntity<ApiResponse<String>> test() {
        return ResponseEntity.ok(
            ApiResponse.success("User Service is working!", 
                "Time: " + java.time.LocalDateTime.now())
        );
    }
    
    // API Info endpoint
    @GetMapping("/info")
    public ResponseEntity<ApiResponse<Object>> getApiInfo() {
        java.util.Map<String, Object> info = new java.util.HashMap<>();
        info.put("service", "User Service");
        info.put("version", "1.0");
        info.put("port", 8081);
        info.put("basePath", "/api/users");
        
        return ResponseEntity.ok(
            ApiResponse.success("API Information", info)
        );
    }
}