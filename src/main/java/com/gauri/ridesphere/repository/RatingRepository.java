// src/main/java/com/gauri/cabbookingapplication/repository/RatingRepository.java
package com.gauri.ridesphere.repository;

import com.gauri.ridesphere.entity.Rating;
import com.gauri.ridesphere.entity.Ride;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RatingRepository extends JpaRepository<Rating, Long> {

    Optional<Rating> findByRide(Ride ride);
}