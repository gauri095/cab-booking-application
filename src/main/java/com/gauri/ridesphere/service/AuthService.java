// src/main/java/com/gauri/cabbookingapplication/service/AuthService.java
package com.gauri.ridesphere.service;

import com.gauri.ridesphere.dto.LoginRequest;
import com.gauri.ridesphere.dto.RegisterRequest;
import com.gauri.ridesphere.entity.Driver;
import com.gauri.ridesphere.entity.User;
import com.gauri.ridesphere.repository.DriverRepository;
import com.gauri.ridesphere.repository.UserRepository;
import com.gauri.ridesphere.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final DriverRepository driverRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final UserDetailsService userDetailsService;
    private final JwtUtil jwtUtil;

    public String login(LoginRequest request) {
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
            );
        } catch (BadCredentialsException e) {
            throw new BadCredentialsException("Invalid email or password");
        }

        UserDetails userDetails = userDetailsService.loadUserByUsername(request.getEmail());
        return jwtUtil.generateToken(userDetails);
    }

    public void register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Email already in use");
        }

        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(request.getRole())
                .build();

        user = userRepository.save(user);

        if (request.getRole() == User.Role.ROLE_DRIVER) {
            // Assume driver registration requires vehicle details
            // For simplicity, set defaults – in real app, add to request
            Driver driver = Driver.builder()
                    .user(user)
                    .vehicleNumber("DEFAULT_NUMBER") // replace with request field
                    .vehicleType("DEFAULT_TYPE")
                    .build();
            driverRepository.save(driver);
        }
    }

    public User getCurrentUser(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
    }
}