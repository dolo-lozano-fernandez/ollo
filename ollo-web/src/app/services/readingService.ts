import { inject, Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { LatestReading } from '../models/latest-reading.model';
import { HttpClient } from '@angular/common/http';
import { ReadingPoint } from '../models/reading-point.model';
import { Sensor } from '../models/sensor-model';
import { UpdateSensorLimits } from '../models/update-sensor-limits.model';

@Injectable({ providedIn: 'root' })
export class ReadingsService {
  readonly httpClient = inject(HttpClient);

  getLatest(): Observable<LatestReading[]> {
    return this.httpClient.get<LatestReading[]>('/api/readings/latest');
  }

  getHistory(tag: string, from: string, to: string): Observable<ReadingPoint[]> {
    return this.httpClient.get<ReadingPoint[]>('/api/readings', { params: { tag, from, to } });
  }

  getSensors(): Observable<Sensor[]> {
    return this.httpClient.get<Sensor[]>('/api/sensors');
  }

  updateLimits(id:number,updateSensorLimits: UpdateSensorLimits):Observable<Sensor>{
    return this.httpClient.put<Sensor>(`/api/sensors/${id}/limits`,updateSensorLimits)
  }
}
