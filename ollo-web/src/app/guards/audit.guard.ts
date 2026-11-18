import { inject } from '@angular/core';
import { CanActivateFn, Router } from '@angular/router';
import { AuthService } from '../services/authService';

export const auditGuard: CanActivateFn = () => {
const router = inject(Router);
  const authService = inject(AuthService)
  if (authService.canViewAudit()) {
    return true;
  }

  router.navigate(['/forbidden']);
  return false;
};
