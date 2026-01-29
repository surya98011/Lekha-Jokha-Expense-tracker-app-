package com.example.backend.service; // Defines the package for authentication-related logic

import com.example.backend.model.User; // Imports the User model for database interactions
import com.example.backend.repository.UserRepository; // Imports the UserRepository for database access
import com.twilio.Twilio; // Imports Twilio core for SMS functionality
import com.twilio.rest.api.v2010.account.Message; // Imports the Twilio Message class for sending SMS
import com.twilio.type.PhoneNumber; // Imports Twilio PhoneNumber for formatting phone numbers
import org.springframework.beans.factory.annotation.Value; // Imports Value for reading properties from application.properties
import org.springframework.beans.factory.annotation.Autowired; // Imports Autowired for dependency injection
import org.springframework.stereotype.Service; // Marks this class as a Spring Service bean

import java.time.LocalDateTime; // Imports LocalDateTime for handling OTP expiration
import java.util.Optional; // Imports Optional for handling nullable user lookups
import java.util.Random; // Imports Random for generating OTP codes

@Service // Tells Spring that this class contains business logic
public class AuthService { // Declares the AuthService class

    @Autowired // Dynamically injects the UserRepository implementation
    private UserRepository userRepository; // Interface for performing user CRUD operations

    @Value("${twilio.account.sid}") // Binds the twilio.account.sid property from application.properties
    private String twilioAccountSid; // The Twilio Account SID for API authentication

    @Value("${twilio.auth.token}") // Binds the twilio.auth.token property
    private String twilioAuthToken; // The Twilio Auth Token for API authentication

    @Value("${twilio.phone.number}") // Binds the twilio.phone.number property
    private String twilioPhoneNumber; // The sender phone number registered in Twilio

    public void generateOtp(String mobileNumber) { // Method to create and send a one-time password
        String otp = String.format("%04d", new Random().nextInt(10000)); // Generates a random 4-digit code formatted as
                                                                         // a string
        Optional<User> userOpt = userRepository.findByMobileNumber(mobileNumber); // Checks if a user already exists
                                                                                  // with this mobile number

        User user; // Declares a user object
        if (userOpt.isPresent()) { // If the user already exists in the database
            user = userOpt.get(); // Retrieve the existing user
        } else { // If this is a new mobile number
            user = new User(); // Create a new user instance
            user.setMobileNumber(mobileNumber); // Assign the mobile number to the new user
        }

        user.setOtp(otp); // Store the generated OTP in the user record
        user.setOtpExpiry(LocalDateTime.now().plusMinutes(5)); // Set the OTP to expire 5 minutes from now
        userRepository.save(user); // Persist the user (and the OTP) to the database

        System.out.println("OTP for " + mobileNumber + ": " + otp); // Outputs the OTP to the server logs for debugging
        sendSms(mobileNumber, otp); // Triggers the method to send the OTP via Twilio SMS
    }

    private void sendSms(String mobileNumber, String otp) { // Helper method to handle international SMS delivery
        if (twilioAccountSid == null || twilioAccountSid.startsWith("ACxxxx") // Checks if the Account SID is invalid or
                                                                              // placeholder
                || twilioAuthToken.equals("your_auth_token_here")) { // Checks if the Auth Token is the default
                                                                     // placeholder
            System.out.println("[WARNING] Twilio credentials not configured. SMS not sent to " + mobileNumber); // Logs
                                                                                                                // a
                                                                                                                // warning
                                                                                                                // if
                                                                                                                // Twilio
                                                                                                                // isn't
                                                                                                                // set
                                                                                                                // up
            return; // Aborts the SMS sending process
        }

        try { // Wraps the API call in a try block to handle network or API errors
            Twilio.init(twilioAccountSid, twilioAuthToken); // Initializes the Twilio client with credentials
            String formattedMobile = mobileNumber.startsWith("+") ? mobileNumber : "+91" + mobileNumber; // Ensures the
                                                                                                         // number has
                                                                                                         // the +91
                                                                                                         // prefix
                                                                                                         // (India) if
                                                                                                         // missing

            Message message = Message.creator( // Constructs the SMS message
                    new PhoneNumber(formattedMobile), // Recipient's phone number
                    new PhoneNumber(twilioPhoneNumber), // Sender's Twilio phone number
                    "Your Lekha Jokha OTP is: " + otp).create(); // The body of the text message

            System.out.println("SMS sent successfully to " + mobileNumber + ". SID: " + message.getSid()); // Logs the
                                                                                                           // Twilio
                                                                                                           // Message
                                                                                                           // SID upon
                                                                                                           // success
        } catch (Exception e) { // Catches any exceptions during the Twilio API call
            System.err.println("Failed to send SMS to " + mobileNumber + ": " + e.getMessage()); // Logs the error
                                                                                                 // message to the error
                                                                                                 // stream
        }
    }

    public User verifyOtp(String mobileNumber, String otp) { // Method to validate an OTP entered by the user
        System.out.println("[DEBUG] Verifying OTP for mobile: " + mobileNumber + ", OTP: " + otp); // Debug log starting
                                                                                                   // the verification
        Optional<User> userOpt = userRepository.findByMobileNumber(mobileNumber); // Finds the user associated with the
                                                                                  // mobile number
        if (userOpt.isPresent()) { // If the user exists
            User user = userOpt.get(); // Retrieves the user object
            System.out.println("[DEBUG] User found. Stored OTP: " + user.getOtp() + ", Expiry: " + user.getOtpExpiry()); // Debug
                                                                                                                         // log
                                                                                                                         // showing
                                                                                                                         // stored
                                                                                                                         // data
            System.out.println("[DEBUG] Current time: " + LocalDateTime.now()); // Debug log showing server's current
                                                                                // time
            if (user.getOtp() != null && user.getOtp().equals(otp) // Validates that the provided OTP matches the stored
                                                                   // one
                    && user.getOtpExpiry().isAfter(LocalDateTime.now())) { // Validates that the OTP has not yet expired
                System.out.println("[DEBUG] OTP verified successfully!"); // Success log
                user.setOtp(null); // Clears the OTP code so it cannot be reused
                user.setOtpExpiry(null); // Clears the expiration timestamp
                return userRepository.save(user); // Saves the updated user (logged in state) and returns it
            } else { // If any validation check fails
                System.out.println("[DEBUG] OTP verification failed. Match: " // Log specific failure reasons
                        + (user.getOtp() != null && user.getOtp().equals(otp)) + ", Not expired: "
                        + (user.getOtpExpiry() != null && user.getOtpExpiry().isAfter(LocalDateTime.now())));
            }
        } else { // If no user record exists for that number
            System.out.println("[DEBUG] User not found for mobile: " + mobileNumber); // Log failure to find user
        }
        return null; // Returns null if verification failed
    }
}
