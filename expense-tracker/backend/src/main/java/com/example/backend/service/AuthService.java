package com.example.backend.service;

import com.example.backend.model.User;
import com.example.backend.repository.UserRepository;
import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Value("${twilio.account.sid}")
    private String twilioAccountSid;

    @Value("${twilio.auth.token}")
    private String twilioAuthToken;

    @Value("${twilio.phone.number}")
    private String twilioPhoneNumber;

    public void generateOtp(String mobileNumber) {
        String otp = String.format("%04d", new Random().nextInt(10000));
        Optional<User> userOpt = userRepository.findByMobileNumber(mobileNumber);

        User user;
        if (userOpt.isPresent()) {
            user = userOpt.get();
        } else {
            user = new User();
            user.setMobileNumber(mobileNumber);
        }

        user.setOtp(otp);
        user.setOtpExpiry(LocalDateTime.now().plusMinutes(5));
        userRepository.save(user);

        System.out.println("OTP for " + mobileNumber + ": " + otp); // Log OTP to console
        sendSms(mobileNumber, otp);
    }

    private void sendSms(String mobileNumber, String otp) {
        if (twilioAccountSid == null || twilioAccountSid.startsWith("ACxxxx")
                || twilioAuthToken.equals("your_auth_token_here")) {
            System.out.println("[WARNING] Twilio credentials not configured. SMS not sent to " + mobileNumber);
            return;
        }

        try {
            Twilio.init(twilioAccountSid, twilioAuthToken);
            String formattedMobile = mobileNumber.startsWith("+") ? mobileNumber : "+91" + mobileNumber;

            Message message = Message.creator(
                    new PhoneNumber(formattedMobile),
                    new PhoneNumber(twilioPhoneNumber),
                    "Your Lekha Jokha OTP is: " + otp).create();

            System.out.println("SMS sent successfully to " + mobileNumber + ". SID: " + message.getSid());
        } catch (Exception e) {
            System.err.println("Failed to send SMS to " + mobileNumber + ": " + e.getMessage());
        }
    }

    public User verifyOtp(String mobileNumber, String otp) {
        System.out.println("[DEBUG] Verifying OTP for mobile: " + mobileNumber + ", OTP: " + otp);
        Optional<User> userOpt = userRepository.findByMobileNumber(mobileNumber);
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            System.out.println("[DEBUG] User found. Stored OTP: " + user.getOtp() + ", Expiry: " + user.getOtpExpiry());
            System.out.println("[DEBUG] Current time: " + LocalDateTime.now());
            if (user.getOtp() != null && user.getOtp().equals(otp)
                    && user.getOtpExpiry().isAfter(LocalDateTime.now())) {
                System.out.println("[DEBUG] OTP verified successfully!");
                user.setOtp(null); // Clear OTP after use
                user.setOtpExpiry(null);
                return userRepository.save(user);
            } else {
                System.out.println("[DEBUG] OTP verification failed. Match: "
                        + (user.getOtp() != null && user.getOtp().equals(otp)) + ", Not expired: "
                        + (user.getOtpExpiry() != null && user.getOtpExpiry().isAfter(LocalDateTime.now())));
            }
        } else {
            System.out.println("[DEBUG] User not found for mobile: " + mobileNumber);
        }
        return null; // Invalid OTP
    }
}
