package com.gauri.ridesphere.service;

import com.gauri.ridesphere.entity.Driver;
import com.gauri.ridesphere.entity.User;
import com.gauri.ridesphere.repository.DriverRepository;
import com.gauri.ridesphere.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DriverService {

    private final DriverRepository driverRepository;
    private final UserRepository userRepository;

    @Transactional(readOnly = true)
    public Driver getDriverByUser(User user) {
        return driverRepository.findByUser(user)
                .orElseThrow(() -> new IllegalStateException(
                        "No driver profile found for user: " + user.getEmail()));
    }
    /**
     * Retrieves the driver profile associated with the current authenticated user.
     * Throws an exception if no driver profile is linked.
     */
    @Transactional(readOnly = true)
    public Driver getCurrentDriver(User user) {
        return driverRepository.findByUser(user)
                .orElseThrow(() -> new IllegalStateException(
                        "No driver profile found for user: " + user.getEmail() +
                                ". Please complete driver onboarding first."));
    }
    @Transactional
    public void updateAvailability(User user, boolean isAvailable) {
        Driver driver = getDriverByUser(user);
        driver.setAvailable(isAvailable);
        driverRepository.save(driver);
    }

    @Transactional(readOnly = true)
    public List<Driver> getAvailableDrivers() {
        return driverRepository.findAvailableDrivers();
    }

    @Transactional
    public Driver createDriverProfile(User user, String vehicleNumber, String vehicleType) {
        if (driverRepository.findByUser(user).isPresent()) {
            throw new IllegalStateException("Driver profile already exists for this user");
        }

        Driver driver = Driver.builder()
                .user(user)
                .vehicleNumber(vehicleNumber)
                .vehicleType(vehicleType)
                .isAvailable(true)
                .rating(0.0)
                .build();

        return driverRepository.save(driver);
    }

    // Optional: update driver rating after a ride (called from RatingService)
    @Transactional
    public void updateDriverRating(Long driverId, int newRating) {
        Driver driver = driverRepository.findById(driverId)
                .orElseThrow(() -> new IllegalArgumentException("Driver not found"));

        // Simple average — in real app use proper weighted average or total count
        double currentRating = driver.getRating();
        // assume you also track number of ratings somewhere
        // here just naive average for demo
        driver.setRating((currentRating + newRating) / 2.0);

        driverRepository.save(driver);
    }

}