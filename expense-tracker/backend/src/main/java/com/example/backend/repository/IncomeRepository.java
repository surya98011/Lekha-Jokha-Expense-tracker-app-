package com.example.backend.repository; // Defines the package for income data access objects

import com.example.backend.model.Income; // Imports the Income entity class
import org.springframework.data.jpa.repository.JpaRepository; // Imports JpaRepository for base database functionality
import java.time.LocalDate; // Imports LocalDate for date-based queries
import java.util.List; // Imports List for method return types

public interface IncomeRepository extends JpaRepository<Income, Long> { // Interface for Income entity with Long primary
                                                                        // key
    List<Income> findByUserId(Long userId); // Custom query method to find all income records by a specific user ID

    List<Income> findByUserIdAndDateBetween(Long userId, LocalDate startDate, LocalDate endDate); // Custom query to
                                                                                                  // find user incomes
                                                                                                  // between two dates
}
