package com.gauri.ridesphere.service;

import com.gauri.ridesphere.dto.RideRequest;
import com.gauri.ridesphere.dto.RideResponse;
import com.gauri.ridesphere.entity.Driver;
import com.gauri.ridesphere.entity.Ride;
import com.gauri.ridesphere.entity.User;
import com.gauri.ridesphere.mapper.RideMapper;
import com.gauri.ridesphere.repository.DriverRepository;
import com.gauri.ridesphere.repository.RideRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RideService {

    private final RideRepository rideRepository;
    private final DriverRepository driverRepository;
    private final RideMapper rideMapper;

    /**
     * Books a new ride for the rider.
     * Creates a PENDING ride with estimated fare.
     */
    @Transactional
    public RideResponse bookRide(RideRequest request, User rider) {
        Ride ride = Ride.builder()
                .rider(rider)
                .pickupLocation(request.getPickupLocation())
                .dropLocation(request.getDropLocation())
                .fare(calculateFare(request))
                .status(Ride.Status.PENDING)
                .build();

        ride = rideRepository.save(ride);
        return rideMapper.toResponse(ride);
    }

    /**
     * Driver accepts a pending ride.
     * Assigns the driver and changes status to ACCEPTED.
     */
    @Transactional
    public RideResponse acceptRide(Long rideId, Driver driver) {
        Ride ride = rideRepository.findById(rideId)
                .orElseThrow(() -> new IllegalArgumentException("Ride not found with id: " + rideId));

        if (ride.getStatus() != Ride.Status.PENDING) {
            throw new IllegalStateException(
                    "Ride is no longer available for acceptance (current status: " + ride.getStatus() + ")");
        }

        if (!driver.isAvailable()) {
            throw new IllegalStateException("Driver is currently unavailable");
        }

        ride.setDriver(driver);
        ride.setStatus(Ride.Status.ACCEPTED);

        ride = rideRepository.save(ride);

        // Optional: mark driver as busy (depends on your business rules)
        // driver.setAvailable(false);
        // driverRepository.save(driver);

        return rideMapper.toResponse(ride);
    }

    /**
     * Returns all pending rides without assigned driver.
     * Used by drivers to see available requests.
     */
    @Transactional(readOnly = true)
    public List<RideResponse> getAvailableRides() {
        return rideRepository.findPendingRides().stream()
                .map(rideMapper::toResponse)
                .collect(Collectors.toList());
    }

    /**
     * Returns all rides booked by the given rider.
     */
    @Transactional(readOnly = true)
    public List<RideResponse> getMyRides(User rider) {
        return rideRepository.findByRider(rider).stream()
                .map(rideMapper::toResponse)
                .collect(Collectors.toList());
    }
    @Transactional(readOnly = true)
    public Ride getRideById(Long rideId) {
        return rideRepository.findById(rideId)
                .orElseThrow(() -> new IllegalArgumentException("Ride not found with id: " + rideId));
    }
    /**
     * Returns all rides accepted or completed by the given driver.
     */
    @Transactional(readOnly = true)
    public List<RideResponse> getMyTrips(Driver driver) {
        return rideRepository.findByDriver(driver).stream()
                .map(rideMapper::toResponse)
                .collect(Collectors.toList());
    }

    /**
     * Updates the status of a ride (e.g., IN_PROGRESS, COMPLETED, CANCELLED).
     * Use this when driver starts or ends the trip.
     */
    @Transactional
    public RideResponse updateRideStatus(Long rideId, Ride.Status newStatus) {
        Ride ride = rideRepository.findById(rideId)
                .orElseThrow(() -> new IllegalArgumentException("Ride not found with id: " + rideId));

        // Optional: add business rules (e.g. cannot go back from COMPLETED)
        if (ride.getStatus() == Ride.Status.COMPLETED && newStatus != Ride.Status.COMPLETED) {
            throw new IllegalStateException("Cannot change status of a completed ride");
        }

        ride.setStatus(newStatus);
        ride = rideRepository.save(ride);

        return rideMapper.toResponse(ride);
    }

    /**
     * Placeholder fare calculation.
     * In production: integrate real distance API (e.g. OSRM, GraphHopper, Google Maps).
     */
    private Double calculateFare(RideRequest request) {
        // For demo: fixed base + distance
        double baseFare = 50.0;
        double perKmRate = 15.0;
        double estimatedDistanceKm = 10.0; // ← replace with real calculation

        // Example: use request params if you pass lat/lng
        // double distance = calculateDistance(request.getPickupLat(), request.getPickupLng(), ...);
        // return baseFare + (distance * perKmRate);

        return baseFare + (estimatedDistanceKm * perKmRate);
    }


    // Optional: helper for real distance calculation (add when you integrate API)
    // private double calculateDistance(double lat1, double lon1, double lat2, double lon2) {
    //     // Haversine formula or external call
    // }
}