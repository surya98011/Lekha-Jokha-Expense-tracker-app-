package com.example.backend.model; // Defines the package for data models/entities

import jakarta.persistence.Entity; // Imports JPA Entity annotation to map this class to a database table
import jakarta.persistence.GeneratedValue; // Imports annotation for primary key generation strategy
import jakarta.persistence.GenerationType; // Imports enum for generation types (like IDENTITY)
import jakarta.persistence.Id; // Imports Id annotation to mark the primary key field
import lombok.Data; // Imports Lombok Data for automatic getters, setters, and other boilerplate
import lombok.NoArgsConstructor; // Imports Lombok for a default no-args constructor
import lombok.AllArgsConstructor; // Imports Lombok for a constructor with all fields

@Entity // Tells JPA that this class is a persistent entity mapped to a table
@Data // Generates getters, setters, toString, equals, and hashCode methods
      // automatically
@NoArgsConstructor // Generates a constructor with no parameters (required by JPA)
@AllArgsConstructor // Generates a constructor with all fields as parameters
public class Category { // Declares the Category entity class
    @Id // Marks this field as the primary key of the table
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Configures the ID to be auto-incremented by the database
    private Long id; // Unique identifier for the category

    private String name; // Name of the category (e.g., Food, Transport, Rent)

    // Can add type if we want to categorize income vs expense, but usually
    // categories are for expenses.
    // Let's keep it simple for now.
}
