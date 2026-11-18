import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { EventLog } from '../models/eventLog.model';


@Injectable({providedIn: 'root'})
export class EventLogService {

  http = inject(HttpClient)

  getEvents():Observable<EventLog[]>{
    return this.http.get<EventLog[]>('/api/events')
  }

}
