package com.example.backend.repository; // Defines the package for monthly budget data access objects

import com.example.backend.model.MonthlyBudget; // Imports the MonthlyBudget entity class
import org.springframework.data.jpa.repository.JpaRepository; // Imports JpaRepository for standard database operations
import org.springframework.stereotype.Repository; // Marks this interface as a Spring Data repository
import java.util.Optional; // Imports Optional for safe null handling on budget lookups

@Repository // Tells Spring to manage database exceptions and create a repository bean
public interface MonthlyBudgetRepository extends JpaRepository<MonthlyBudget, Long> { // Interface for MonthlyBudget
                                                                                      // entity with Long primary key
    Optional<MonthlyBudget> findByCategoryId(Long categoryId); // Custom query method to find a specific budget by its
                                                               // category ID
}
