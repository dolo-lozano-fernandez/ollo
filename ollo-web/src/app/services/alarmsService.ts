import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { PendingAlarm } from '../models/pending-alarm.model';
import { AlarmHistory } from '../models/alarm-history.model';

@Injectable({ providedIn: 'root' })
export class AlarmService {
  private http = inject(HttpClient);

  getPending(): Observable<PendingAlarm[]> {
    return this.http.get<PendingAlarm[]>('/api/alarms/pending');
  }

  acknowledge(id: number, comment: string): Observable<void> {
    return this.http.post<void>(`/api/alarms/${id}/acknowledge`, { comment: comment });
  }

  getHistory(from: string, to: string): Observable<AlarmHistory[]> {
    return this.http.get<AlarmHistory[]>('/api/alarms', { params: { from, to } });
  }
}
