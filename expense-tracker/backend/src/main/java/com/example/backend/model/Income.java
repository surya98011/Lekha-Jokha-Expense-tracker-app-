package com.example.backend.model; // Defines the package for data models/entities

import jakarta.persistence.Entity; // Imports JPA Entity annotation
import jakarta.persistence.GeneratedValue; // Imports ID generation annotation
import jakarta.persistence.GenerationType; // Imports ID strategy enum
import jakarta.persistence.Id; // Imports primary key annotation
import lombok.Data; // Imports Lombok Data for automatic boilerplate
import lombok.NoArgsConstructor; // Imports Lombok no-args constructor
import lombok.AllArgsConstructor; // Imports Lombok all-args constructor
import java.math.BigDecimal; // Imports BigDecimal for financial precision
import java.time.LocalDate; // Imports LocalDate for income dates

@Entity // Marks this class as a persistent entity mapped to a table
@Data // Generates getters, setters, and other common methods
@NoArgsConstructor // Default constructor required by JPA
@AllArgsConstructor // Constructor with all fields
public class Income { // Declares the Income entity class
    @Id // Sets this field as the primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Database handles ID incrementing
    private Long id; // Unique identifier for the income record

    private String source; // The origin of the income (e.g., Salary, Freelance)
    private BigDecimal amount; // The monetary value of the income
    private LocalDate date; // The date the income was received

    @jakarta.persistence.ManyToOne // Defines a many-to-one relationship with the User entity
    @jakarta.persistence.JoinColumn(name = "user_id") // Maps the foreign key column to user_id
    private User user; // The user who owns this income record
}
