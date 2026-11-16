import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { Observable } from 'rxjs';

@Injectable({ providedIn: 'root' })
export class DemoService {
  private http = inject(HttpClient);

  triggerScenario(scenario: string): Observable<void> {
    return this.http.post<void>(`/api/demo/scenario/${scenario}`, {});
  }
}
