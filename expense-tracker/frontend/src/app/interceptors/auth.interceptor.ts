import { HttpInterceptorFn } from '@angular/common/http';
import { inject } from '@angular/core';
import { AuthService } from '../services/auth.service';

export const authInterceptor: HttpInterceptorFn = (req, next) => {
    const authService = inject(AuthService);
    const user = authService.getCurrentUser();

    console.log('Intercepting request:', req.url);

    if (user && user.id) {
        console.log('Adding X-User-ID header:', user.id);
        const authReq = req.clone({
            setHeaders: {
                'X-User-ID': user.id.toString()
            }
        });
        return next(authReq);
    }

    console.warn('User ID not found, request might fail if it requires authentication');
    return next(req);
};
