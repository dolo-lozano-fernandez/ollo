import { Component, inject, signal, OnInit } from '@angular/core';
import { LatestReading } from '../../models/latest-reading.model';
import { VariableCard } from '../../components/variable-card/variable-card';
import { ReadingsService } from '../../services/readingService';
import { catchError, EMPTY, of, switchMap, timer } from 'rxjs';
import { toSignal } from '@angular/core/rxjs-interop';
import { ProcessSynoptic } from '../../components/process-synoptic/process-synoptic';
@Component({
  selector: 'app-home',
  standalone: true,
  imports: [VariableCard, ProcessSynoptic],
  templateUrl: './home.html',
})
export class Home {
  private readingsService = inject(ReadingsService);
  readings = toSignal(timer(0, 1000).pipe(switchMap(() => this.readingsService.getLatest().pipe(catchError(()=>EMPTY)))), {
    initialValue: [] as LatestReading[],
  });
}
