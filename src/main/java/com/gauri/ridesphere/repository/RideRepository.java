// src/main/java/com/gauri/cabbookingapplication/repository/RideRepository.java
package com.gauri.ridesphere.repository;

import com.gauri.ridesphere.entity.Driver;
import com.gauri.ridesphere.entity.Ride;
import com.gauri.ridesphere.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RideRepository extends JpaRepository<Ride, Long> {


    List<Ride> findByRider(User rider);
    List<Ride> findByDriver(Driver driver);
    List<Ride> findByStatus(Ride.Status status);

    // Custom query example
    @Query("SELECT r FROM Ride r WHERE r.status = 'PENDING' AND r.driver IS NULL")
    List<Ride> findPendingRides();

}