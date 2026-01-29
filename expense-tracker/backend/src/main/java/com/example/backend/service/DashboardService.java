package com.example.backend.service; // Defines the package for dashboard statistics logic

import com.example.backend.repository.ExpenseRepository; // Imports the ExpenseRepository for retrieving expense data
import com.example.backend.repository.IncomeRepository; // Imports the IncomeRepository for retrieving income data
import org.springframework.beans.factory.annotation.Autowired; // Imports Autowired for dependency injection
import org.springframework.stereotype.Service; // Marks this class as a Spring Service component
import java.math.BigDecimal; // Imports BigDecimal for precise financial calculations
import java.time.LocalDate; // Imports LocalDate for date manipulation
import java.util.HashMap; // Imports HashMap for creating the response map
import java.util.Map; // Imports Map for structured return types

@Service // Tells Spring to manage this class as a service bean
public class DashboardService { // Declares the DashboardService class

    @Autowired // Injects the ExpenseRepository automatically
    private ExpenseRepository expenseRepository; // Repository for accessing expense records

    @Autowired // Injects the IncomeRepository automatically
    private IncomeRepository incomeRepository; // Repository for accessing income records

    public Map<String, Object> getMonthlyStats(Long userId) { // Method to calculate financial statistics for the
                                                              // current month
        LocalDate now = LocalDate.now(); // Gets the current date from the system
        LocalDate startDate = now.withDayOfMonth(1); // Sets the start date to the first day of the current month
        LocalDate endDate = now.withDayOfMonth(now.lengthOfMonth()); // Sets the end date to the last day of the current
                                                                     // month

        BigDecimal totalIncome = incomeRepository.findByUserIdAndDateBetween(userId, startDate, endDate).stream() // Fetches
                                                                                                                  // current
                                                                                                                  // month's
                                                                                                                  // incomes
                                                                                                                  // as
                                                                                                                  // a
                                                                                                                  // stream
                .map(i -> i.getAmount()) // Extracts the amount from each income record
                .reduce(BigDecimal.ZERO, BigDecimal::add); // Sums up all the income amounts starting from zero

        BigDecimal totalExpense = expenseRepository.findByUserIdAndDateBetween(userId, startDate, endDate).stream() // Fetches
                                                                                                                    // current
                                                                                                                    // month's
                                                                                                                    // expenses
                                                                                                                    // as
                                                                                                                    // a
                                                                                                                    // stream
                .map(e -> e.getAmount()) // Extracts the amount from each expense record
                .reduce(BigDecimal.ZERO, BigDecimal::add); // Sums up all the expense amounts starting from zero

        BigDecimal balance = totalIncome.subtract(totalExpense); // Calculates the remaining balance (Income minus
                                                                 // Expense)

        Map<String, Object> stats = new HashMap<>(); // Creates a map to hold the calculated statistics
        stats.put("totalIncome", totalIncome); // Adds the total income to the map
        stats.put("totalExpense", totalExpense); // Adds the total expense to the map
        stats.put("balance", balance); // Adds the calculated balance to the map

        return stats; // Returns the map containing all monthly financial stats
    }
}
