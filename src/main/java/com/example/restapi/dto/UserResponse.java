package com.example.restapi.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Data Transfer Object (DTO) representing a user response.
 * This class is used to transfer user data from the service layer to the API layer. 
 * 
 * @author Spring Boot REST API
 * @version 1.0
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserResponse {
    
    /**
     * The unique identifier of the user.
     */
    private Long id;
    
    /**
     * The age of the user.
     */
    private double Age;
    
    /**
     * The full name of the user.
     */
    private String name;
    
    /**
     * The email address of the user.
     * Must be a valid email format.
     */
    private String email;
    
    /**
     * The timestamp when the user was created.
     * This field is automatically set when the user is first persisted.
     */
    private LocalDateTime createdAt;
    
    /**
     * The timestamp when the user was last updated.
     * This field is automatically updated whenever the user entity is modified.
     */
    private LocalDateTime updatedAt;
}


