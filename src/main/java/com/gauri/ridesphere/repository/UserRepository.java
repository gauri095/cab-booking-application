

package com.gauri.ridesphere.repository;

import com.gauri.ridesphere.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    // Very useful during registration - check if email is already taken
    boolean existsByEmail(String email);

    // Optional: if you ever need case-insensitive lookup
    // Optional<User> findByEmailIgnoreCase(String email);
}