// src/main/java/com/gauri/cabbookingapplication/controller/DriverController.java
package com.gauri.ridesphere.controller;

import com.gauri.ridesphere.dto.DriverAvailabilityRequest;
import com.gauri.ridesphere.entity.Driver;
import com.gauri.ridesphere.entity.User;
import com.gauri.ridesphere.service.AuthService;
import com.gauri.ridesphere.service.DriverService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/drivers")
@RequiredArgsConstructor
@PreAuthorize("hasAuthority('DRIVER')")
public class DriverController {

    private final DriverService driverService;
    private final AuthService authService;

    @GetMapping("/me")
    public ResponseEntity<Driver> getCurrentDriver(Authentication authentication) {
        User user = authService.getCurrentUser(authentication.getName());
        Driver driver = driverService.getDriverByUser(user);
        return ResponseEntity.ok(driver);
    }

    @PutMapping("/availability")
    public ResponseEntity<Void> updateAvailability(
            @RequestBody DriverAvailabilityRequest request,
            Authentication authentication) {

        User user = authService.getCurrentUser(authentication.getName());
        driverService.updateAvailability(user, request.isAvailable());
        return ResponseEntity.ok().build();
    }

    @GetMapping("/available")
    public ResponseEntity<List<Driver>> getAvailableDrivers() {
        return ResponseEntity.ok(driverService.getAvailableDrivers());
    }
}