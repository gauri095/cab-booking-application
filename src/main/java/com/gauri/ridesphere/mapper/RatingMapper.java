package com.gauri.ridesphere.mapper;

import com.gauri.ridesphere.dto.RatingResponse;
import com.gauri.ridesphere.entity.Rating;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface RatingMapper {

    @Mapping(target = "ratingId", source = "id")
    @Mapping(target = "rideId", source = "ride.id")
    @Mapping(target = "ratingValue", source = "rating")
    @Mapping(target = "feedback", source = "feedback")
    @Mapping(target = "createdAt", source = "createdAt")
    RatingResponse toResponse(Rating rating);
}