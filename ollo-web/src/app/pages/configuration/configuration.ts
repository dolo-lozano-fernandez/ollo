import { Component, inject } from '@angular/core';
import { ReadingsService } from '../../services/readingService';
import { rxResource } from '@angular/core/rxjs-interop';
import { Loading } from '../../components/loading/loading';
import { DecimalPipe } from '@angular/common';
import { SENSOR_TYPE_LABELS } from '../../models/sensor-type-labels';
@Component({
  imports: [Loading,DecimalPipe],
  selector: 'app-configuration',
  styleUrl: './configuration.css',
  templateUrl: './configuration.html',
})
export class Configuration {
  readingService = inject(ReadingsService);

  sensorsResource = rxResource({
    stream: () => this.readingService.getSensors(),
    defaultValue: [],
  });

sensorTypeLabels =SENSOR_TYPE_LABELS
}
