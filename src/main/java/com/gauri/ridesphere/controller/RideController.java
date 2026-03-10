// src/main/java/com/gauri/cabbookingapplication/controller/RideController.java
package com.gauri.ridesphere.controller;

import com.gauri.ridesphere.dto.RideRequest;
import com.gauri.ridesphere.dto.RideResponse;
import com.gauri.ridesphere.entity.Driver;
import com.gauri.ridesphere.entity.User;
import com.gauri.ridesphere.service.AuthService;
import com.gauri.ridesphere.service.DriverService;
import com.gauri.ridesphere.service.RideService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rides")
@RequiredArgsConstructor
public class RideController {

    private final RideService rideService;
    private final AuthService authService;
    private final DriverService driverService;   // ← add this

    @PostMapping
    public ResponseEntity<RideResponse> bookRide(
            @RequestBody RideRequest request,
            Authentication authentication) {
        User rider = authService.getCurrentUser(authentication.getName());
        RideResponse response = rideService.bookRide(request, rider);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/{id}/accept")
    public ResponseEntity<Void> acceptRide(
            @PathVariable Long id,
            Authentication authentication) {
        User currentUser = authService.getCurrentUser(authentication.getName());
        Driver driver = driverService.getCurrentDriver(currentUser);
        rideService.acceptRide(id, driver);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/available")
    public ResponseEntity<List<RideResponse>> getAvailableRides() {
        return ResponseEntity.ok(rideService.getAvailableRides());
    }

    @GetMapping("/my-rides")
    public ResponseEntity<List<RideResponse>> getMyRides(Authentication authentication) {
        User user = authService.getCurrentUser(authentication.getName());
        return ResponseEntity.ok(rideService.getMyRides(user));
    }

    @GetMapping("/my-trips")
    public ResponseEntity<List<RideResponse>> getMyTrips(Authentication authentication) {
        User currentUser = authService.getCurrentUser(authentication.getName());
        Driver driver = driverService.getCurrentDriver(currentUser);
        return ResponseEntity.ok(rideService.getMyTrips(driver));
    }
}