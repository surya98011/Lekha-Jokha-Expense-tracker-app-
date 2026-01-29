import { HttpInterceptorFn } from '@angular/common/http'; // Imports the helper type for HTTP interceptors
import { inject } from '@angular/core'; // Imports functional dependency injection tool
import { AuthService } from './services/auth.service'; // Imports authentication service to access user state

export const authInterceptor: HttpInterceptorFn = (req, next) => { // Defines a global interceptor to process all outgoing HTTP requests
    const authService = inject(AuthService); // Resolves the AuthService dependency
    const user = authService.getCurrentUser(); // Checks for an active user session

    if (user && user.id) { // If a valid session exists with a user ID
        const authReq = req.clone({ // Clones the original request as it is immutable
            setHeaders: { // Injects the identity header into the cloned request
                'X-User-ID': user.id.toString() // Attaches the user's ID for backend data isolation
            }
        });
        return next(authReq); // Forwards the modified request to the next handler in the chain
    }

    return next(req); // Forwards the original request if no user session is detected
};
