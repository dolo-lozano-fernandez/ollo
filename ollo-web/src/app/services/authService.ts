import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { Observable, tap } from 'rxjs';
import { LoginResponse } from '../models/login-response.model';
import { Login } from '../pages/login/login';
import { LoginRequest } from '../models/login-request.model';

@Injectable({ providedIn: 'root' })
export class AuthService {
  private http = inject(HttpClient);

  login(login: LoginRequest): Observable<LoginResponse> {
    return this.http
      .post<LoginResponse>('/api/auth/login', login)
      .pipe(tap((loginResponse) => localStorage.setItem('token', loginResponse.token)));
  }

  logout() {
    localStorage.removeItem('token');
  }


  isAdmin(): boolean {
    return this.getRoles().includes('ROLE_ADMIN');
  }


  getRoles(): string[] {
    const token: string | null = localStorage.getItem('token');

    if (token === null) {
      return [];
    }

    const content = token.split('.')[1];

    const payload = JSON.parse(atob(content));
    return payload.roles ?? [];
  }

  canViewAudit(): boolean {
    return this.getRoles().includes('ROLE_ADMIN') || this.getRoles().includes('ROLE_SUPERVISOR');
  }


   canConfigure(): boolean {
    return this.getRoles().includes('ROLE_ADMIN') || this.getRoles().includes('ROLE_SUPERVISOR');
  }
}
