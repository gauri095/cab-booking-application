// src/main/java/com/gauri/cabbookingapplication/dto/RideRequest.java
package com.gauri.ridesphere.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class RideRequest {

    @NotBlank(message = "Pickup location is required")
    private String pickupLocation;

    @NotBlank(message = "Drop location is required")
    private String dropLocation;

    private String vehicleType; // optional
}