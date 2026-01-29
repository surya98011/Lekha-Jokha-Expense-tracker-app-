package com.example.backend.model; // Defines the package for data models/entities

import jakarta.persistence.*; // Imports all JPA annotations (Entity, Column, etc.)
import lombok.Data; // Imports Lombok Data for automatic boilerplate methods
import lombok.NoArgsConstructor; // Imports Lombok for a default constructor
import lombok.AllArgsConstructor; // Imports Lombok for a constructor with all arguments
import java.time.LocalDateTime; // Imports LocalDateTime for OTP expiration handling

@Entity // Marks this class as a persistent database entity
@Data // Generates getters, setters, and common utility methods automatically
@NoArgsConstructor // Required default constructor for JPA
@AllArgsConstructor // Constructor with all fields included
@Table(name = "app_user") // Maps this entity to 'app_user' table because 'user' is a reserved SQL keyword
public class User { // Declares the User entity class
    @Id // Marks this field as the primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Database auto-increments the primary key
    private Long id; // Unique identifier for the user

    @Column(unique = true, nullable = false) // Ensures mobileNumber is unique and cannot be null in the DB
    private String mobileNumber; // The user's registered mobile number

    private String otp; // The numeric one-time password sent to the user
    private LocalDateTime otpExpiry; // The timestamp when the current OTP will expire
}
