package com.example.backend; // The root package for the backend application

import org.springframework.boot.SpringApplication; // Imports the utility to launch Spring apps
import org.springframework.boot.autoconfigure.SpringBootApplication; // Imports the annotation for auto-configuration

@SpringBootApplication // Enables auto-configuration, component scanning, and additional configuration
public class BackendApplication { // The main entry point class for the Spring Boot application

	public static void main(String[] args) { // Main method that executes when the JAR is run
		SpringApplication.run(BackendApplication.class, args); // Starts the Spring application context and the embedded
																// server
	}

	@org.springframework.context.annotation.Bean // Marks this method as a bean producer for the Spring context
	public org.springframework.boot.CommandLineRunner demo( // Method to run specific code once the application has
															// started
			com.example.backend.repository.CategoryRepository repository) { // Injects the CategoryRepository for
																			// initial data setup
		return (args) -> { // Returns a lambda that executes on startup
			if (repository.count() == 0) { // Checks if the category table is currently empty
				repository.save(new com.example.backend.model.Category(null, "Salary")); // Adds a default 'Salary'
																							// category
				repository.save(new com.example.backend.model.Category(null, "Rent")); // Adds a default 'Rent' category
				repository.save(new com.example.backend.model.Category(null, "Food")); // Adds a default 'Food' category
				repository.save(new com.example.backend.model.Category(null, "Travel")); // Adds a default 'Travel'
																							// category
				repository.save(new com.example.backend.model.Category(null, "Utilities")); // Adds a default
																							// 'Utilities' category
				repository.save(new com.example.backend.model.Category(null, "Entertainment")); // Adds a default
																								// 'Entertainment'
																								// category
				repository.save(new com.example.backend.model.Category(null, "Healthcare")); // Adds a default
																								// 'Healthcare' category
			}
		};
	}
}
