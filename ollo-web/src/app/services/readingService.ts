import { inject, Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { LatestReading } from '../models/latest-reading.model';
import { HttpClient } from '@angular/common/http';

@Injectable({ providedIn: 'root' })
export class ReadingsService {

  readonly httpClient = inject(HttpClient);


  getLatest(): Observable<LatestReading[]> {
   return this.httpClient.get<LatestReading[]>('/api/readings/latest');
  }
}
