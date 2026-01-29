package com.example.backend.controller; // Defines the package for dashboard-related controllers

import com.example.backend.service.DashboardService; // Imports the DashboardService for data aggregation
import org.springframework.beans.factory.annotation.Autowired; // Imports Autowired for dependency injection
import org.springframework.web.bind.annotation.*; // Imports Spring Web annotations
import java.util.Map; // Imports Map for structured JSON responses

@RestController // Marks this class as a REST controller
@RequestMapping("/api/dashboard") // Base URL mapping for dashboard endpoints
@CrossOrigin(origins = "http://localhost:4200") // CORS configuration for Angular frontend
public class DashboardController { // Declares the DashboardController class

    @Autowired // Automatically injects the DashboardService bean
    private DashboardService dashboardService; // Service that calculates dashboard statistics

    @GetMapping("/stats") // Maps GET requests for /api/dashboard/stats
    public Map<String, Object> getMonthlyStats(@RequestHeader("X-User-ID") Long userId) { // Fetches monthly stats for a
                                                                                          // user identified by header
        return dashboardService.getMonthlyStats(userId); // Returns a map of dashboard statistics (income, expenses,
                                                         // etc.)
    }
}
