// src/main/java/com/gauri/cabbookingapplication/dto/RideResponse.java
package com.gauri.ridesphere.dto;

import com.gauri.ridesphere.entity.Ride;
import lombok.Data;

@Data
public class RideResponse {

    private Long id;
    private String pickupLocation;
    private String dropLocation;
    private Double fare;
    private Ride.Status status;
}