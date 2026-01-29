package com.example.backend.repository; // Defines the package for expense data access objects

import com.example.backend.model.Expense; // Imports the Expense entity class
import org.springframework.data.jpa.repository.JpaRepository; // Imports JpaRepository for base database functionality
import java.time.LocalDate; // Imports LocalDate for date-based queries
import java.util.List; // Imports List for method return types

public interface ExpenseRepository extends JpaRepository<Expense, Long> { // Interface for Expense entity with Long
                                                                          // primary key
    List<Expense> findByUserId(Long userId); // Custom query method to find all expenses by a specific user ID

    List<Expense> findByUserIdAndDateBetween(Long userId, LocalDate startDate, LocalDate endDate); // Custom query to
                                                                                                   // find user expenses
                                                                                                   // between two dates

    List<Expense> findByUserIdAndCategoryId(Long userId, Long categoryId); // Custom query to find user expenses within
                                                                           // a specific category
}
