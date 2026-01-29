package com.example.backend.model; // Defines the package for data models/entities

import jakarta.persistence.Entity; // Imports JPA Entity annotation
import jakarta.persistence.GeneratedValue; // Imports ID generation annotation
import jakarta.persistence.GenerationType; // Imports ID strategy enum
import jakarta.persistence.Id; // Imports primary key annotation
import jakarta.persistence.ManyToOne; // Imports ManyToOne for relational mapping
import jakarta.persistence.JoinColumn; // Imports JoinColumn for foreign key mapping
import lombok.Data; // Imports Lombok Data for automatic boilerplate
import lombok.NoArgsConstructor; // Imports Lombok no-args constructor
import lombok.AllArgsConstructor; // Imports Lombok all-args constructor
import java.math.BigDecimal; // Imports BigDecimal for financial precision

@Entity // Marks this class as a persistent database entity
@Data // Generates getters, setters, and common utility methods
@NoArgsConstructor // Default constructor required by JPA
@AllArgsConstructor // Constructor with all fields
public class MonthlyBudget { // Declares the MonthlyBudget entity class
    @Id // Sets this field as the primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Database auto-increments the ID
    private Long id; // Unique identifier for the budget record

    @ManyToOne // Defines a many-to-one relationship with the Category entity
    @JoinColumn(name = "category_id") // Maps the foreign key to the category_id column
    private Category category; // The category for which the budget is set

    private BigDecimal budgetAmount; // The maximum amount allowed for this category in a month

    // Maybe a specific month/year? Or general monthly budget?
    // Let's assume general monthly budget for now, unless user specifies varying
    // budgets per month.
    // For simplicity, let's keep it general per category.
}
