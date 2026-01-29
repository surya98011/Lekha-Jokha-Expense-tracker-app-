import { Component, ChangeDetectorRef } from '@angular/core'; // Imports core Angular Component and change detection utilities
import { CommonModule } from '@angular/common'; // Imports CommonModule for built-in directives like *ngIf
import { FormsModule } from '@angular/forms'; // Imports FormsModule for two-way data binding with ngModel
import { AuthService } from '../../services/auth.service'; // Imports the custom authentication service

@Component({ // Decorator to define the metadata for the Login component
    selector: 'app-login', // Defines the custom HTML tag used to represent this component
    standalone: true, // Marks this as a standalone component that doesn't need to be declared in an @NgModule
    imports: [CommonModule, FormsModule], // Declares the modules needed by this component's template
    templateUrl: './login.html', // Path to the external HTML template file
    styleUrls: ['./login.css'] // Path to the external CSS styles file
})
export class LoginComponent { // Declares the LoginComponent class
    mobileNumber: string = ''; // Property to store the user's mobile number from the input field
    otp: string = ''; // Property to store the entered OTP from the input field
    otpSent: boolean = false; // Flag to toggle the UI between mobile number entry and OTP verification

    constructor(private authService: AuthService, private cdr: ChangeDetectorRef) { } // Injects dependencies via the constructor

    onSendOtp() { // Method called when the user clicks 'Send OTP'
        console.log('Sending OTP to mobile:', this.mobileNumber); // Logs the action to the browser console
        this.otp = ''; // Resets the OTP field in case of previous attempts
        this.authService.sendOtp(this.mobileNumber).subscribe({ // Calls the auth service to send the OTP
            next: () => { // Callback for successful HTTP response
                console.log('OTP sent successfully, showing OTP section'); // Success log
                this.otpSent = true; // Sets the flag to true to display the OTP input section
                this.cdr.detectChanges(); // Manually triggers change detection to update the view immediately
                alert('OTP sent! Check the backend console.'); // Notifies the user with a browser alert
            },
            error: (e) => { // Callback for HTTP error response
                console.error(e); // Logs the error details for debugging
                alert('Failed to send OTP.'); // Notifies the user of the failure
            }
        });
    }

    resetForm() { // Method to clear the current login state
        this.otpSent = false; // Switches UI back to mobile number entry
        this.otp = ''; // Clears the OTP input value
    }

    onVerifyOtp() { // Method called when the user clicks 'Verify OTP'
        console.log('Verifying OTP:', this.otp, 'for mobile:', this.mobileNumber); // Logs the verification attempt
        this.authService.verifyOtp(this.mobileNumber, this.otp).subscribe({ // Calls the auth service to verify the code
            next: (user) => { // Callback for successful verification (received user object)
                console.log('OTP verified successfully, user:', user); // Success log
                this.authService.login(user); // Calls the service to store user data and navigate to the dashboard
            },
            error: (e) => { // Callback for invalid or expired OTP
                console.error('OTP verification failed:', e); // Logs the error
                alert('Invalid OTP. Error: ' + (e.error?.message || e.message || 'Unknown error')); // Shows the specific error to the user
            }
        });
    }
}
