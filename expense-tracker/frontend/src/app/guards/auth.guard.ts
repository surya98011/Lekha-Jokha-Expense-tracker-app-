import { Injectable } from '@angular/core'; // Imports the Injectable decorator
import { CanActivate, Router, UrlTree } from '@angular/router'; // Imports routing guard and utility types
import { AuthService } from '../services/auth.service'; // Imports the auth service to check login state

@Injectable({ // Marks this class as an injectable service
    providedIn: 'root' // Specified global scope for the guard
})
export class AuthGuard implements CanActivate { // Guard class that implements CanActivate logic

    constructor(private authService: AuthService, private router: Router) { } // Injects auth service and router

    canActivate(): boolean | UrlTree { // Method that determines if a route can be loaded
        if (this.authService.isLoggedIn()) { // Checks if the user is currently authenticated
            return true; // Allows navigation to the requested route
        }
        return this.router.createUrlTree(['/login']); // Redirects unauthenticated users back to the login page
    }
}
