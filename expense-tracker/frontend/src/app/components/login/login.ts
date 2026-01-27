import { Component, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { AuthService } from '../../services/auth.service';

@Component({
    selector: 'app-login',
    standalone: true,
    imports: [CommonModule, FormsModule],
    templateUrl: './login.html',
    styleUrls: ['./login.css']
})
export class LoginComponent {
    mobileNumber: string = '';
    otp: string = '';
    otpSent: boolean = false;

    constructor(private authService: AuthService, private cdr: ChangeDetectorRef) { }

    onSendOtp() {
        console.log('Sending OTP to mobile:', this.mobileNumber);
        this.otp = ''; // Clear OTP field
        this.authService.sendOtp(this.mobileNumber).subscribe({
            next: () => {
                console.log('OTP sent successfully, showing OTP section');
                this.otpSent = true;
                this.cdr.detectChanges();
                alert('OTP sent! Check the backend console.');
            },
            error: (e) => {
                console.error(e);
                alert('Failed to send OTP.');
            }
        });
    }

    resetForm() {
        this.otpSent = false;
        this.otp = '';
    }

    onVerifyOtp() {
        console.log('Verifying OTP:', this.otp, 'for mobile:', this.mobileNumber);
        this.authService.verifyOtp(this.mobileNumber, this.otp).subscribe({
            next: (user) => {
                console.log('OTP verified successfully, user:', user);
                this.authService.login(user);
            },
            error: (e) => {
                console.error('OTP verification failed:', e);
                alert('Invalid OTP. Error: ' + (e.error?.message || e.message || 'Unknown error'));
            }
        });
    }
}
