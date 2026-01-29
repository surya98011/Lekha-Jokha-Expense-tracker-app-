package com.example.backend.config; // Defines the package for application configuration classes

import org.springframework.context.annotation.Configuration; // Imports Configuration annotation for Spring config beans
import org.springframework.web.servlet.config.annotation.CorsRegistry; // Imports CorsRegistry for managing CORS settings
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer; // Imports WebMvcConfigurer for customizing Spring MVC

@Configuration // Tells Spring that this class contains bean definitions and configuration
public class WebConfig implements WebMvcConfigurer { // Implements WebMvcConfigurer to override MVC settings

    @Override // Indicates that we are overriding a method from the WebMvcConfigurer interface
    public void addCorsMappings(CorsRegistry registry) { // Method to configure Cross-Origin Resource Sharing (CORS)
        registry.addMapping("/**") // Applies these CORS rules to all endpoints in the application
                .allowedOrigins("http://localhost:4200") // Allows requests specifically from the Angular dev server
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS") // Permits these HTTP methods from the
                                                                           // frontend
                .allowedHeaders("*") // Allows all headers in the incoming requests
                .allowCredentials(true); // Permits sending cookies or authentication headers with requests
    }
}
