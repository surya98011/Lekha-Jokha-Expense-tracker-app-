import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Router } from '@angular/router';

@Injectable({
    providedIn: 'root'
})
export class AuthService {
    private apiUrl = 'http://localhost:8080/api/auth';
    private currentUserKey = 'currentUser';

    constructor(private http: HttpClient, private router: Router) { }

    sendOtp(mobileNumber: string): Observable<any> {
        return this.http.post(`${this.apiUrl}/send-otp`, { mobileNumber });
    }

    verifyOtp(mobileNumber: string, otp: string): Observable<any> {
        return this.http.post(`${this.apiUrl}/verify-otp`, { mobileNumber, otp });
    }

    login(user: any): void {
        localStorage.setItem(this.currentUserKey, JSON.stringify(user));
        // Redirect to dashboard after login
        this.router.navigate(['/dashboard']);
    }

    logout(): void {
        localStorage.removeItem(this.currentUserKey);
        this.router.navigate(['/login']);
    }

    getCurrentUser(): any {
        const userStr = localStorage.getItem(this.currentUserKey);
        return userStr ? JSON.parse(userStr) : null;
    }

    isLoggedIn(): boolean {
        return !!this.getCurrentUser();
    }
}
