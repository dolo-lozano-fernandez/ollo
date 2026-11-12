import { Component, inject, signal } from '@angular/core';
import { Router, RouterLink, RouterLinkActive, RouterOutlet } from '@angular/router';
import { Logo } from '../logo/logo';
import { AuthService } from '../../services/authService';
import { map, timer } from 'rxjs';
import { toSignal } from '@angular/core/rxjs-interop';
import { DatePipe } from '@angular/common';

@Component({
  imports: [Logo, RouterOutlet, RouterLink, RouterLinkActive, DatePipe],
  selector: 'app-layout',
  styleUrl: './layout.css',
  templateUrl: './layout.html',
})
export class Layout {
  private authService = inject(AuthService);
  private router = inject(Router);

  onLogout() {
    this.authService.logout();
    this.router.navigate(['login']);
  }

  now = toSignal(timer(0, 1000).pipe(map(() => new Date())), { initialValue: new Date() });
}
