package com.example.backend.controller; // Defines the package for income-related controllers

import com.example.backend.model.Income; // Imports the Income model class
import com.example.backend.service.IncomeService; // Imports the IncomeService to handle business logic
import org.springframework.beans.factory.annotation.Autowired; // Imports Autowired for dependency injection
import org.springframework.http.ResponseEntity; // Imports ResponseEntity for HTTP status and body control
import org.springframework.web.bind.annotation.*; // Imports Spring Web annotations for REST handling
import java.util.List; // Imports List for returning collections of incomes

@RestController // Marks this class as a RESTful web controller
@RequestMapping("/api/incomes") // Base URL mapping for all income endpoints
@CrossOrigin(origins = "http://localhost:4200") // Allows cross-origin requests from the Angular app
public class IncomeController { // Declares the IncomeController class

    @Autowired // Injects the IncomeService instance automatically
    private IncomeService incomeService; // Service for income data operations

    @GetMapping // Maps HTTP GET requests to this method for the base path
    public List<Income> getAllIncomes(@RequestHeader("X-User-ID") Long userId) { // Method to fetch all incomes for a
                                                                                 // specific user, takes userId from
                                                                                 // request header
        return incomeService.getAllIncomes(userId); // Calls service to retrieve all income records for the user
    }

    @GetMapping("/{id}") // Maps GET requests with an ID parameter (e.g., /api/incomes/1)
    public ResponseEntity<Income> getIncomeById(@PathVariable Long id) { // Method to fetch a specific income by its ID
        return incomeService.getIncomeById(id) // Calls service to find income by ID
                .map(ResponseEntity::ok) // If found, wraps it in a 200 OK response
                .orElse(ResponseEntity.notFound().build()); // If not found, returns a 404 Not Found response
    }

    @PostMapping // Maps HTTP POST requests to this method for creating a new income
    public Income createIncome(@RequestBody Income income, @RequestHeader("X-User-ID") Long userId) { // Method to
                                                                                                      // create an
                                                                                                      // income, takes
                                                                                                      // JSON from body
                                                                                                      // and userId from
                                                                                                      // header
        return incomeService.createIncome(income, userId); // Calls service to save the new income with user association
    }

    @DeleteMapping("/{id}") // Maps HTTP DELETE requests for a specific ID
    public ResponseEntity<Void> deleteIncome(@PathVariable Long id) { // Method to delete an income by its ID
        incomeService.deleteIncome(id); // Calls service to remove the income record
        return ResponseEntity.noContent().build(); // Returns a 204 No Content response upon success
    }
}
