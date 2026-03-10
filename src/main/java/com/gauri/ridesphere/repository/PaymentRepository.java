// src/main/java/com/gauri/cabbookingapplication/repository/PaymentRepository.java
package com.gauri.ridesphere.repository;

import com.gauri.ridesphere.entity.Payment;
import com.gauri.ridesphere.entity.Ride;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {

    Optional<Payment> findByRide(Ride ride);
}