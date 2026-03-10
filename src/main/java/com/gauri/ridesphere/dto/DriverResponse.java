// Example DTO
package com.gauri.ridesphere.dto;

import lombok.Data;

@Data
public class DriverResponse {
    private Long driverId;
    private Long userId;
    private String userName;
    private String userEmail;
    private String vehicleNumber;
    private String vehicleType;
    private boolean isAvailable;
    private double rating;
}