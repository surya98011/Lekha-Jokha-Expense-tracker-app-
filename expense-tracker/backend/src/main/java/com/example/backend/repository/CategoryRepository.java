package com.example.backend.repository; // Defines the package for category data access objects

import com.example.backend.model.Category; // Imports the Category entity class
import org.springframework.data.jpa.repository.JpaRepository; // Imports JpaRepository for standard CRUD methods
import org.springframework.stereotype.Repository; // Marks this interface as a Spring Data repository

@Repository // Tells Spring to create a bean and handle exception translation for this
            // interface
public interface CategoryRepository extends JpaRepository<Category, Long> { // Interface for Category entity with Long
                                                                            // primary key
}
