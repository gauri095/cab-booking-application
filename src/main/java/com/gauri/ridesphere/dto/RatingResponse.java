// Example DTO
package com.gauri.ridesphere.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class RatingResponse {
    private Long ratingId;
    private Long rideId;
    private Integer ratingValue;
    private String feedback;
    private LocalDateTime createdAt;
}