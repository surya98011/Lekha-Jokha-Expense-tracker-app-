package com.example.backend.controller; // Defines the package for expense-related controllers

import com.example.backend.model.Expense; // Imports the Expense model class
import com.example.backend.service.ExpenseService; // Imports the ExpenseService to handle business logic
import org.springframework.beans.factory.annotation.Autowired; // Imports Autowired for dependency injection
import org.springframework.http.ResponseEntity; // Imports ResponseEntity for HTTP status and body control
import org.springframework.web.bind.annotation.*; // Imports Spring Web annotations for REST handling
import java.util.List; // Imports List for returning collections of expenses

@RestController // Marks this class as a RESTful web controller
@RequestMapping("/api/expenses") // Base URL mapping for all expense endpoints
@CrossOrigin(origins = "http://localhost:4200") // Allows cross-origin requests from the Angular app
public class ExpenseController { // Declares the ExpenseController class

    @Autowired // Injects the ExpenseService instance automatically
    private ExpenseService expenseService; // Service for expense data operations

    @GetMapping // Maps HTTP GET requests to this method for the base path
    public List<Expense> getAllExpenses(@RequestHeader("X-User-ID") Long userId) { // Method to fetch all expenses for a
                                                                                   // specific user, takes userId from
                                                                                   // request header
        return expenseService.getAllExpenses(userId); // Calls service to retrieve all expense records for the user
    }

    @GetMapping("/{id}") // Maps GET requests with an ID parameter (e.g., /api/expenses/1)
    public ResponseEntity<Expense> getExpenseById(@PathVariable Long id) { // Method to fetch a specific expense by its
                                                                           // ID
        return expenseService.getExpenseById(id) // Calls service to find expense by ID
                .map(ResponseEntity::ok) // If found, wraps it in a 200 OK response
                .orElse(ResponseEntity.notFound().build()); // If not found, returns a 404 Not Found response
    }

    @PostMapping // Maps HTTP POST requests to this method for creating a new expense
    public Expense createExpense(@RequestBody Expense expense, @RequestHeader("X-User-ID") Long userId) { // Method to
                                                                                                          // create an
                                                                                                          // expense,
                                                                                                          // takes JSON
                                                                                                          // from body
                                                                                                          // and userId
                                                                                                          // from header
        return expenseService.createExpense(expense, userId); // Calls service to save the new expense with user
                                                              // association
    }

    @DeleteMapping("/{id}") // Maps HTTP DELETE requests for a specific ID
    public ResponseEntity<Void> deleteExpense(@PathVariable Long id) { // Method to delete an expense by its ID
        expenseService.deleteExpense(id); // Calls service to remove the expense record
        return ResponseEntity.noContent().build(); // Returns a 204 No Content response upon success
    }
}
