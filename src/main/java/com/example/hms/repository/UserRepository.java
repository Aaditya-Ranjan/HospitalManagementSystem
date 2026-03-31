package com.example.hms.repository;

import com.example.hms.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * UserRepository - database access for User entity
 * findByEmail used by Spring Security to load user for authentication
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Find user by email - used for login authentication
    Optional<User> findByEmail(String email);

    // Check if email already registered - used for duplicate check on register
    boolean existsByEmail(String email);
}
