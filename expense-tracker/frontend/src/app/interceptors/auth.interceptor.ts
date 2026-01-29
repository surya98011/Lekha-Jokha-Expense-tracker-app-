import { HttpInterceptorFn } from '@angular/common/http'; // Imports the function type for HTTP interceptors
import { inject } from '@angular/core'; // Imports the inject function to access services in functional interceptors
import { AuthService } from '../services/auth.service'; // Imports the auth service to get user session data

export const authInterceptor: HttpInterceptorFn = (req, next) => { // Functional interceptor to modify outgoing HTTP requests
    const authService = inject(AuthService); // Resolves the AuthService instance
    const user = authService.getCurrentUser(); // Retrieves the logged-in user details

    console.log('Intercepting request:', req.url); // Logs every outgoing request URL for debugging

    if (user && user.id) { // Checks if a user is logged in and has a valid ID
        console.log('Adding X-User-ID header:', user.id); // Logs the addition of the identity header
        const authReq = req.clone({ // Clones the request to make modifications (requests are immutable)
            setHeaders: { // Adds the security and tracking headers to the cloned request
                'X-User-ID': user.id.toString() // Attaches the user's database ID as a header
            }
        });
        return next(authReq); // Passes the modified request along the interceptor chain
    }

    console.warn('User ID not found, request might fail if it requires authentication'); // Warns if no user session is active
    return next(req); // Passes the original request if no user is found
};
