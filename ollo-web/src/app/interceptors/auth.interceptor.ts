import { inject } from '@angular/core';
import { HttpErrorResponse, HttpInterceptorFn } from '@angular/common/http';
import { Router } from '@angular/router';
import { catchError, throwError } from 'rxjs';
import { AuthService } from '../services/authService';

export const authInterceptor: HttpInterceptorFn = (req, next) => {
  const authService = inject(AuthService);
  const router = inject(Router);

  const token: string | null = localStorage.getItem('token');

  const request = token ? req.clone({ setHeaders: { Authorization: `Bearer ${token}` } }) : req;

  return next(request).pipe(
    catchError((error: HttpErrorResponse) => {
      const isLoginRequest = req.url.includes('/auth/login');

      if (error.status === 401 && !isLoginRequest) {
        authService.logout();
        router.navigate(['/unauthorized']);
      }
      if (error.status === 403) {
        router.navigate(['/forbidden']);
      }
      if (error.status >= 500) {
        router.navigate(['/server-error']);
      }
      return throwError(() => error);
    }),
  );
};
