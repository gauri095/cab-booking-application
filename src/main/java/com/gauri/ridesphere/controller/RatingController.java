// src/main/java/com/gauri/cabbookingapplication/controller/RatingController.java
package com.gauri.ridesphere.controller;

import com.gauri.ridesphere.dto.RatingRequest;
import com.gauri.ridesphere.entity.Ride;
import com.gauri.ridesphere.entity.User;
import com.gauri.ridesphere.service.AuthService;
import com.gauri.ridesphere.service.RatingService;
import com.gauri.ridesphere.service.RideService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ratings")
@RequiredArgsConstructor
public class RatingController {

    private final RatingService ratingService;
    private final RideService rideService;
    private final AuthService authService;

    @PostMapping("/{rideId}")
    public ResponseEntity<Void> submitRating(
            @PathVariable Long rideId,
            @RequestBody RatingRequest request,
            Authentication authentication) {

        User user = authService.getCurrentUser(authentication.getName());
        Ride ride = rideService.getRideById(rideId);

        // Basic validation: only rider can rate driver after completion
        if (!ride.getRider().getId().equals(user.getId())) {
            return ResponseEntity.status(403).build();
        }

        if (ride.getStatus() != Ride.Status.COMPLETED) {
            return ResponseEntity.badRequest().build();
        }

        ratingService.submitRating(ride, user.getId(), request.getRating(), request.getFeedback());
        return ResponseEntity.ok().build();
    }

    @GetMapping("/ride/{rideId}")
    public ResponseEntity<?> getRatingForRide(@PathVariable Long rideId) {
        return ratingService.getRatingForRide(rideId)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}