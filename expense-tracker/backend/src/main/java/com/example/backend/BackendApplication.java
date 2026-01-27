package com.example.backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(BackendApplication.class, args);
	}

	@org.springframework.context.annotation.Bean
	public org.springframework.boot.CommandLineRunner demo(
			com.example.backend.repository.CategoryRepository repository) {
		return (args) -> {
			if (repository.count() == 0) {
				repository.save(new com.example.backend.model.Category(null, "Salary"));
				repository.save(new com.example.backend.model.Category(null, "Rent"));
				repository.save(new com.example.backend.model.Category(null, "Food"));
				repository.save(new com.example.backend.model.Category(null, "Travel"));
				repository.save(new com.example.backend.model.Category(null, "Utilities"));
				repository.save(new com.example.backend.model.Category(null, "Entertainment"));
				repository.save(new com.example.backend.model.Category(null, "Healthcare"));
			}
		};
	}
}
