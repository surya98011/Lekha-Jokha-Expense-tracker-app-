package com.example.backend.service; // Defines the package for category-related business logic

import com.example.backend.model.Category; // Imports the Category entity class
import com.example.backend.repository.CategoryRepository; // Imports the CategoryRepository for database access
import org.springframework.beans.factory.annotation.Autowired; // Imports Autowired for dependency injection
import org.springframework.stereotype.Service; // Marks this class as a Spring Service component
import java.util.List; // Imports List for handling collections of categories
import java.util.Optional; // Imports Optional for safe null handling on lookups

@Service // Tells Spring to manage this class as a service bean
public class CategoryService { // Declares the CategoryService class

    @Autowired // Injects the CategoryRepository dependency automatically
    private CategoryRepository categoryRepository; // Repository interface for category database operations

    public List<Category> getAllCategories() { // Method to retrieve all category records
        return categoryRepository.findAll(); // Calls the repository to fetch all categories from the database
    }

    public Optional<Category> getCategoryById(Long id) { // Method to find a specific category by its primary key
        return categoryRepository.findById(id); // Returns an Optional containing the category if found, or empty if not
    }

    public Category createCategory(Category category) { // Method to save a new category to the database
        return categoryRepository.save(category); // Persists the category object and returns the saved instance
    }

    public void deleteCategory(Long id) { // Method to remove a category from the database by its ID
        categoryRepository.deleteById(id); // Calls the repository to delete the record with the matching ID
    }
}
