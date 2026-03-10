package com.gauri.ridesphere.service;

import com.gauri.ridesphere.entity.Driver;
import com.gauri.ridesphere.entity.Rating;
import com.gauri.ridesphere.entity.Ride;
import com.gauri.ridesphere.repository.DriverRepository;
import com.gauri.ridesphere.repository.RatingRepository;
import com.gauri.ridesphere.repository.RideRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class RatingService {

    private final RatingRepository ratingRepository;
    private final RideRepository rideRepository;
    private final DriverRepository driverRepository;
    private final DriverService driverService;

    @Transactional
    public Rating submitRating(Ride ride, Long raterId, int ratingValue, String feedback) {
        if (ratingRepository.findByRide(ride).isPresent()) {
            throw new IllegalStateException("Ride already rated");
        }

        if (ratingValue < 1 || ratingValue > 5) {
            throw new IllegalArgumentException("Rating must be between 1 and 5");
        }

        Rating rating = Rating.builder()
                .ride(ride)
                .rating(ratingValue)
                .feedback(feedback)
                .build();

        rating = ratingRepository.save(rating);

        // Update driver rating (simple average for demo)
        Driver driver = ride.getDriver();
        if (driver != null) {
            driverService.updateDriverRating(driver.getId(), ratingValue);
        }

        return rating;
    }

    @Transactional(readOnly = true)
    public Optional<Rating> getRatingForRide(Long rideId) {
        Ride ride = rideRepository.findById(rideId)
                .orElseThrow(() -> new IllegalArgumentException("Ride not found"));

        return ratingRepository.findByRide(ride);
    }
}