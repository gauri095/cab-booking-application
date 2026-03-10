// src/main/java/com/gauri/cabbookingapplication/repository/DriverRepository.java
package com.gauri.ridesphere.repository;

import com.gauri.ridesphere.entity.Driver;
import com.gauri.ridesphere.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DriverRepository extends JpaRepository<Driver, Long> {

    Optional<Driver> findByUser(User user);

    @Query("SELECT d FROM Driver d WHERE d.isAvailable = true")
    List<Driver> findAvailableDrivers();
}