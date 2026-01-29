package com.example.backend.service; // Defines the package for income-related business logic

import com.example.backend.model.Income; // Imports the Income entity class
import com.example.backend.model.User; // Imports the User entity class for association
import com.example.backend.repository.IncomeRepository; // Imports the IncomeRepository for database operations
import com.example.backend.repository.UserRepository; // Imports the UserRepository for database operations
import org.springframework.beans.factory.annotation.Autowired; // Imports Autowired for dependency injection
import org.springframework.stereotype.Service; // Marks this class as a Spring Service component

import java.time.LocalDate; // Imports LocalDate for handling income dates
import java.util.List; // Imports List for handling collections of incomes
import java.util.Optional; // Imports Optional for safe null handling on lookups

@Service // Tells Spring to manage this class as a service bean
public class IncomeService { // Declares the IncomeService class

    @Autowired // Injects the IncomeRepository dependency automatically
    private IncomeRepository incomeRepository; // Repository for income database operations

    @Autowired // Injects the UserRepository dependency automatically
    private UserRepository userRepository; // Repository for user database operations

    public List<Income> getAllIncomes(Long userId) { // Method to fetch all incomes belonging to a specific user
        return incomeRepository.findByUserId(userId); // Calls the repository to query incomes by user ID
    }

    public List<Income> getIncomesByDateRange(Long userId, LocalDate startDate, LocalDate endDate) { // Method to fetch
                                                                                                     // user incomes
                                                                                                     // within a date
                                                                                                     // range
        return incomeRepository.findByUserIdAndDateBetween(userId, startDate, endDate); // Queries the database for user
                                                                                        // incomes between two dates
    }

    public Optional<Income> getIncomeById(Long id) { // Method to find a specific income by its unique ID
        return incomeRepository.findById(id); // Returns an Optional containing the income if found
    }

    public Income createIncome(Income income, Long userId) { // Method to save a new income for a specific user
        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found")); // Retrieves
                                                                                                               // the
                                                                                                               // user
                                                                                                               // or
                                                                                                               // throws
                                                                                                               // an
                                                                                                               // error
                                                                                                               // if not
                                                                                                               // found
        income.setUser(user); // Associates the user with the new income record
        return incomeRepository.save(income); // Persists the income and returns the saved instance
    }

    public void deleteIncome(Long id) { // Method to remove an income record from the database by its ID
        incomeRepository.deleteById(id); // Calls the repository to delete the record with the matching ID
    }
}
