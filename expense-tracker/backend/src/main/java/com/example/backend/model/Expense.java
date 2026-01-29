package com.example.backend.model; // Defines the package for data models/entities

import jakarta.persistence.Entity; // Imports JPA Entity annotation
import jakarta.persistence.GeneratedValue; // Imports annotation for primary key generation
import jakarta.persistence.GenerationType; // Imports enum for generation strategy
import jakarta.persistence.Id; // Imports Id annotation for the primary key
import jakarta.persistence.ManyToOne; // Imports ManyToOne for relational mapping (many expenses to one category/user)
import jakarta.persistence.JoinColumn; // Imports JoinColumn for specifying the foreign key column
import lombok.Data; // Imports Lombok Data for automatic boilerplate methods
import lombok.NoArgsConstructor; // Imports Lombok for a default constructor
import lombok.AllArgsConstructor; // Imports Lombok for an all-argument constructor
import java.math.BigDecimal; // Imports BigDecimal for financial precision
import java.time.LocalDate; // Imports LocalDate for transaction dates

@Entity // Marks this class as a persistent database entity
@Data // Generates getters, setters, and other utility methods
@NoArgsConstructor // Required default constructor for JPA
@AllArgsConstructor // Useful constructor for creating instances in tests or services
public class Expense { // Declares the Expense entity class
    @Id // Sets this field as the primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-increments the primary key
    private Long id; // Unique internal ID for the expense record

    private String description; // Description of the expense (e.g., "Dinner at Burger King")
    private BigDecimal amount; // The numeric value of the expense (e.g., 25.50)
    private LocalDate date; // The date the expense was incurred

    @ManyToOne // Defines a many-to-one relationship with the Category entity
    @JoinColumn(name = "category_id") // Specifies 'category_id' as the foreign key column in the expense table
    private Category category; // The category object associated with this expense

    @ManyToOne // Defines a many-to-one relationship with the User entity
    @JoinColumn(name = "user_id") // Specifies 'user_id' as the foreign key column for the owner of this expense
    private User user; // The user who logged this expense
}
