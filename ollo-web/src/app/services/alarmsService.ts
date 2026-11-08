import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { PendingAlarm } from '../models/pending-alarm.model';

@Injectable({providedIn: 'root'})
export class AlarmService {

  private http = inject(HttpClient)

getPending():Observable<PendingAlarm[]>{
  return this.http.get<PendingAlarm[]>('/api/alarms/pending');
}


}
