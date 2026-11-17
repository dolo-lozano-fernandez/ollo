import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { DeviceStatus } from '../models/device-status.model';

@Injectable({ providedIn: 'root' })
export class DeviceStatusService {
  http = inject(HttpClient);

  getStatus(): Observable<DeviceStatus> {
    return this.http.get<DeviceStatus>('/api/device/status');
  }
}
