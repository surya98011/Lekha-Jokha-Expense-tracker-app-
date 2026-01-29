package com.example.backend.controller; // Defines the package name for this controller class

import com.example.backend.model.User; // Imports the User entity model
import com.example.backend.service.AuthService; // Imports the AuthService to handle authentication logic
import org.springframework.beans.factory.annotation.Autowired; // Imports Autowired for dependency injection
import org.springframework.http.ResponseEntity; // Imports ResponseEntity for handling HTTP responses
import org.springframework.web.bind.annotation.*; // Imports Spring Web annotations for REST controllers

import java.util.Map; // Imports Map for handling JSON payloads

@RestController // Marks this class as a REST controller where every method returns a domain
                // object instead of a view
@RequestMapping("/api/auth") // Sets the base URL path for all endpoints in this controller
@CrossOrigin(origins = "http://localhost:4200") // Enables Cross-Origin Resource Sharing (CORS) for the Angular frontend
public class AuthController { // Declares the AuthController class

    @Autowired // Automatically injects the AuthService bean into this field
    private AuthService authService; // The service that contains authentication business logic

    @PostMapping("/send-otp") // Maps HTTP POST requests for /api/auth/send-otp to this method
    public ResponseEntity<?> sendOtp(@RequestBody Map<String, String> payload) { // Method to handle OTP sending, takes
                                                                                 // a JSON map as input
        String mobileNumber = payload.get("mobileNumber"); // Extracts the 'mobileNumber' from the request payload
        authService.generateOtp(mobileNumber); // Calls the service to generate and send an OTP to the mobile number
        return ResponseEntity.ok().body(Map.of("message", "OTP sent successfully")); // Returns a 200 OK response with a
                                                                                     // success message
    }

    @PostMapping("/verify-otp") // Maps HTTP POST requests for /api/auth/verify-otp to this method
    public ResponseEntity<?> verifyOtp(@RequestBody Map<String, String> payload) { // Method to handle OTP verification
        String mobileNumber = payload.get("mobileNumber"); // Extracts 'mobileNumber' from the request payload
        String otp = payload.get("otp"); // Extracts 'otp' from the request payload
        User user = authService.verifyOtp(mobileNumber, otp); // Calls the service to verify the OTP and retrieve the
                                                              // user

        if (user != null) { // Checks if the OTP verification was successful and a user was found
            return ResponseEntity.ok().body(user); // Returns a 200 OK response with the user data
        } else { // Executed if verification fails
            return ResponseEntity.badRequest().body(Map.of("message", "Invalid or expired OTP")); // Returns a 400 Bad
                                                                                                  // Request response
                                                                                                  // with an error
                                                                                                  // message
        }
    }
}
