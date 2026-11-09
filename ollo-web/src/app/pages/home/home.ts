import { Component, inject, signal, OnInit } from '@angular/core';
import { LatestReading } from '../../models/latest-reading.model';
import { VariableCard } from '../../components/variable-card/variable-card';
import { ReadingsService } from '../../services/readingService';
import { of, switchMap, timer } from 'rxjs';
import { toSignal } from '@angular/core/rxjs-interop';
import { MOCK_LATEST_READINGS } from '../../mocks/latest-readings.mock';

@Component({
  selector: 'app-home',
  standalone: true,
  imports: [VariableCard],
  templateUrl: './home.html',
})
export class Home {
  private readingsService = inject(ReadingsService);
  readings = toSignal(
    timer(0, 1000).pipe(
      // TODO Eliminar Mock de pruebas
      // switchMap(() => this.readingsService.getLatest())
      switchMap(() => of(MOCK_LATEST_READINGS)),
    ),
    { initialValue: [] as LatestReading[] },
  );
}
