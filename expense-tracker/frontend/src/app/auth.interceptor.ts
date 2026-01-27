import { HttpInterceptorFn } from '@angular/common/http';
import { inject } from '@angular/core';
import { AuthService } from './services/auth.service';

export const authInterceptor: HttpInterceptorFn = (req, next) => {
    const authService = inject(AuthService);
    const user = authService.getCurrentUser();

    if (user && user.id) {
        const authReq = req.clone({
            setHeaders: {
                'X-User-ID': user.id.toString()
            }
        });
        return next(authReq);
    }

    return next(req);
};
