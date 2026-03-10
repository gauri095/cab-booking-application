package com.gauri.ridesphere.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * DTO for user login request.
 * Used in POST /api/auth/login endpoint.
 *
 * Example usage in controller:
 *   public ResponseEntity<?> login(@Valid @RequestBody LoginRequest request)
 */
@Data
public class LoginRequest {

    /**
     * User's email address (used as username for authentication)
     */
    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    @Size(max = 100, message = "Email must not exceed 100 characters")
    private String email;

    /**
     * User's password (plain text – will be validated against hashed value in DB)
     */
    @NotBlank(message = "Password is required")
    @Size(min = 6, max = 100, message = "Password must be between 6 and 100 characters")
    private String password;

}