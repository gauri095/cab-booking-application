// src/main/java/com/gauri/cabbookingapplication/dto/RatingRequest.java
package com.gauri.ridesphere.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class RatingRequest {

    @NotNull
    @Min(1)
    @Max(5)
    private Integer rating;

    private String feedback;
}