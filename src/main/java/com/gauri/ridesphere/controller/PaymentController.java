// src/main/java/com/gauri/cabbookingapplication/controller/PaymentController.java
package com.gauri.ridesphere.controller;

import com.gauri.ridesphere.dto.PaymentRequest;
import com.gauri.ridesphere.dto.PaymentResponse;
import com.gauri.ridesphere.entity.Ride;
import com.gauri.ridesphere.entity.User;
import com.gauri.ridesphere.service.AuthService;
import com.gauri.ridesphere.service.PaymentService;
import com.gauri.ridesphere.service.RideService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;
    private final RideService rideService;
    private final AuthService authService;

    @PostMapping("/{rideId}")
    public ResponseEntity<PaymentResponse> initiatePayment(
            @PathVariable Long rideId,
            @RequestBody PaymentRequest request,
            Authentication authentication) {

        User user = authService.getCurrentUser(authentication.getName());
        Ride ride = rideService.getRideById(rideId);

        // Basic ownership check
        if (!ride.getRider().getId().equals(user.getId())) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        PaymentResponse response = paymentService.initiatePayment(ride, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/{rideId}/confirm")
    public ResponseEntity<PaymentResponse> confirmPayment(
            @PathVariable Long rideId,
            @RequestParam String paymentId) {

        PaymentResponse response = paymentService.confirmPayment(rideId, paymentId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/ride/{rideId}")
    public ResponseEntity<PaymentResponse> getPaymentForRide(@PathVariable Long rideId) {
        PaymentResponse response = paymentService.getPaymentForRide(rideId);
        return ResponseEntity.ok(response);
    }
}