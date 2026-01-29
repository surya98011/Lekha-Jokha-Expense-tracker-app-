package com.example.backend.controller; // Defines the package for category-related controllers

import com.example.backend.model.Category; // Imports the Category model class
import com.example.backend.service.CategoryService; // Imports the CategoryService to handle business logic
import org.springframework.beans.factory.annotation.Autowired; // Imports Autowired for dependency injection
import org.springframework.http.ResponseEntity; // Imports ResponseEntity for HTTP status and body control
import org.springframework.web.bind.annotation.*; // Imports Spring Web annotations for REST handling
import java.util.List; // Imports List for returning snackable collections of categories

@RestController // Marks this class as a RESTful web controller
@RequestMapping("/api/categories") // Base URL mapping for all category endpoints
@CrossOrigin(origins = "http://localhost:4200") // Allows cross-origin requests from the Angular app
public class CategoryController { // Declares the CategoryController class

    @Autowired // Injects the CategoryService instance automatically
    private CategoryService categoryService; // Service for category data operations

    @GetMapping // Maps HTTP GET requests to this method for the base path
    public List<Category> getAllCategories() { // Method to fetch all categories
        return categoryService.getAllCategories(); // Calls service to retrieve all category records
    }

    @GetMapping("/{id}") // Maps GET requests with an ID parameter (e.g., /api/categories/1)
    public ResponseEntity<Category> getCategoryById(@PathVariable Long id) { // Method to fetch a specific category by
                                                                             // its ID
        return categoryService.getCategoryById(id) // Calls service to find category by ID
                .map(ResponseEntity::ok) // If found, wraps it in a 200 OK response
                .orElse(ResponseEntity.notFound().build()); // If not found, returns a 404 Not Found response
    }

    @PostMapping // Maps HTTP POST requests to this method for creating a new category
    public Category createCategory(@RequestBody Category category) { // Method to create a category, takes JSON from
                                                                     // request body
        return categoryService.createCategory(category); // Calls service to save the new category and returns it
    }

    @DeleteMapping("/{id}") // Maps HTTP DELETE requests for a specific ID
    public ResponseEntity<Void> deleteCategory(@PathVariable Long id) { // Method to delete a category by its ID
        categoryService.deleteCategory(id); // Calls service to remove the category record
        return ResponseEntity.noContent().build(); // Returns a 204 No Content response upon success
    }
}
