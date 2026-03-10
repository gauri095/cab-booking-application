// src/main/java/com/gauri/cabbookingapplication/controller/AuthController.java
package com.gauri.ridesphere.controller;

import com.gauri.ridesphere.dto.LoginRequest;
import com.gauri.ridesphere.dto.RegisterRequest;
import com.gauri.ridesphere.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/send-otp")
    public ResponseEntity<?> sendOtp(@RequestBody Map<String, String> body) {
        String phone = body.get("phone");
        if (phone == null || !phone.startsWith("+91") || phone.length() != 13) {
            return ResponseEntity.badRequest().body(Map.of("message", "Invalid phone number"));
        }

        // In real app: generate OTP, send via Twilio/MSG91, store in Redis
        String mockOtp = "123456"; // ← for testing only!
        System.out.println("OTP for " + phone + " is: " + mockOtp);

        return ResponseEntity.ok(Map.of("message", "OTP sent successfully"));
    }

    @PostMapping("/register")
    public ResponseEntity<Void> register(@RequestBody RegisterRequest request) {
        authService.register(request);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}