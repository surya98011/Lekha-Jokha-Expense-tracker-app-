package com.example.backend.repository; // Defines the package for user data access objects

import com.example.backend.model.User; // Imports the User entity class
import org.springframework.data.jpa.repository.JpaRepository; // Imports JpaRepository for standard CRUD and pagination
import java.util.Optional; // Imports Optional for safe null handling on user lookups

public interface UserRepository extends JpaRepository<User, Long> { // Interface for User entity tracking with Long
                                                                    // primary key
    Optional<User> findByMobileNumber(String mobileNumber); // Custom query method to find a specific user by their
                                                            // mobile number
}
