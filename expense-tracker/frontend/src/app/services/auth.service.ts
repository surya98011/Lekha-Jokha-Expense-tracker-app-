import { Injectable } from '@angular/core'; // Imports Injectable for dependency injection
import { HttpClient } from '@angular/common/http'; // Imports HttpClient for authentication network requests
import { Observable } from 'rxjs'; // Imports Observable for async operation handling
import { Router } from '@angular/router'; // Imports Router for navigating after auth events

@Injectable({ // Marks the service as a globally available singleton
    providedIn: 'root' // Registers the service in the root application injector
})
export class AuthService { // Service for managing user authentication and session state
    private apiUrl = '/api/auth'; // Base URL for authentication-related endpoints
    private currentUserKey = 'currentUser'; // Key used to store user data in LocalStorage

    constructor(private http: HttpClient, private router: Router) { } // Injects network and routing dependencies

    sendOtp(mobileNumber: string): Observable<any> { // Method to trigger OTP generation and SMS sending
        return this.http.post(`${this.apiUrl}/send-otp`, { mobileNumber }); // Sends mobile number to the server
    }

    verifyOtp(mobileNumber: string, otp: string): Observable<any> { // Method to validate the received OTP code
        return this.http.post(`${this.apiUrl}/verify-otp`, { mobileNumber, otp }); // Sends mobile and OTP to the server
    }

    login(user: any): void { // Method to establish a user session locally
        localStorage.setItem(this.currentUserKey, JSON.stringify(user)); // Persists the user object as a string in LocalStorage
        // Redirect to dashboard after login
        this.router.navigate(['/dashboard']); // Automatically moves the user to the secure dashboard view
    }

    logout(): void { // Method to terminate the user session locally
        localStorage.removeItem(this.currentUserKey); // Deletes the user data from LocalStorage
        this.router.navigate(['/login']); // Redirects the user back to the login screen
    }

    getCurrentUser(): any { // Method to retrieve the stored user data from the browser session
        const userStr = localStorage.getItem(this.currentUserKey); // Reads the string from LocalStorage
        return userStr ? JSON.parse(userStr) : null; // Parses the JSON string back into an object or returns null if missing
    }

    isLoggedIn(): boolean { // Method to check if an active session exists
        return !!this.getCurrentUser(); // Returns true if a user object is found in LocalStorage
    }
}
