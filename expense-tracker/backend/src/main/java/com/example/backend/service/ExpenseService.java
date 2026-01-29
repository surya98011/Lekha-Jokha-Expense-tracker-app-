package com.example.backend.service; // Defines the package for expense-related business logic

import com.example.backend.model.Expense; // Imports the Expense entity class
import com.example.backend.model.Category; // Imports the Category entity class for association
import com.example.backend.model.User; // Imports the User entity class for association
import com.example.backend.repository.ExpenseRepository; // Imports the ExpenseRepository for database access
import com.example.backend.repository.CategoryRepository; // Imports the CategoryRepository for database access
import com.example.backend.repository.UserRepository; // Imports the UserRepository for database access
import org.springframework.beans.factory.annotation.Autowired; // Imports Autowired for dependency injection
import org.springframework.stereotype.Service; // Marks this class as a Spring Service component

import java.time.LocalDate; // Imports LocalDate for handling expense dates
import java.util.List; // Imports List for handling collections of expenses
import java.util.Optional; // Imports Optional for safe null handling on lookups

@Service // Tells Spring to manage this class as a service bean
public class ExpenseService { // Declares the ExpenseService class

    @Autowired // Injects the ExpenseRepository dependency automatically
    private ExpenseRepository expenseRepository; // Repository for expense database operations

    @Autowired // Injects the CategoryRepository dependency automatically
    private CategoryRepository categoryRepository; // Repository for category database operations

    @Autowired // Injects the UserRepository dependency automatically
    private UserRepository userRepository; // Repository for user database operations

    public List<Expense> getAllExpenses(Long userId) { // Method to fetch all expenses belonging to a specific user
        return expenseRepository.findByUserId(userId); // Calls the repository to query expenses by user ID
    }

    public List<Expense> getExpensesByDateRange(Long userId, LocalDate startDate, LocalDate endDate) { // Method to
                                                                                                       // fetch user
                                                                                                       // expenses
                                                                                                       // within a date
                                                                                                       // range
        return expenseRepository.findByUserIdAndDateBetween(userId, startDate, endDate); // Queries the database for
                                                                                         // user expenses between two
                                                                                         // dates
    }

    public List<Expense> getExpensesByCategory(Long userId, Long categoryId) { // Method to fetch user expenses filtered
                                                                               // by category
        return expenseRepository.findByUserIdAndCategoryId(userId, categoryId); // Queries the database for user
                                                                                // expenses with a specific category ID
    }

    public Optional<Expense> getExpenseById(Long id) { // Method to find a specific expense by its unique ID
        return expenseRepository.findById(id); // Returns an Optional containing the expense if found
    }

    public Expense createExpense(Expense expense, Long userId) { // Method to save a new expense for a specific user
        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found")); // Retrieves
                                                                                                               // the
                                                                                                               // user
                                                                                                               // or
                                                                                                               // throws
                                                                                                               // an
                                                                                                               // error
                                                                                                               // if not
                                                                                                               // found

        if (expense.getCategory() != null && expense.getCategory().getId() != null) { // Checks if a category was
                                                                                      // provided for the expense
            Category category = categoryRepository.findById(expense.getCategory().getId()).orElse(null); // Fetches the
                                                                                                         // category
                                                                                                         // from the
                                                                                                         // database if
                                                                                                         // it exists
            expense.setCategory(category); // Associates the persistent category with the new expense
        }

        expense.setUser(user); // Associates the user with the new expense
        return expenseRepository.save(expense); // Persists the expense and returns the saved instance
    }

    public void deleteExpense(Long id) { // Method to remove an expense from the database by its ID
        expenseRepository.deleteById(id); // Calls the repository to delete the record with the matching ID
    }
}
