import { Component, inject, signal } from '@angular/core';
import { Router, RouterLink, RouterLinkActive, RouterOutlet } from '@angular/router';
import { Logo } from '../logo/logo';
import { AuthService } from '../../services/authService';
import { catchError, map, of, switchMap, timer } from 'rxjs';
import { toSignal } from '@angular/core/rxjs-interop';
import { DatePipe } from '@angular/common';
import { DeviceStatusService } from '../../services/DeviceStatusService';

@Component({
  imports: [Logo, RouterOutlet, RouterLink, RouterLinkActive, DatePipe],
  selector: 'app-layout',
  styleUrl: './layout.css',
  templateUrl: './layout.html',
})
export class Layout {
  private authService = inject(AuthService);
  private router = inject(Router);
  private deviceService = inject(DeviceStatusService);

  onLogout() {
    this.authService.logout();
    this.router.navigate(['login']);
  }

  now = toSignal(timer(0, 1000).pipe(map(() => new Date())), { initialValue: new Date() });

  status = toSignal(
    timer(0, 1000).pipe(
      switchMap(() => this.deviceService.getStatus().pipe(catchError(() => of({ online: false })))),
    ),
  );
}
