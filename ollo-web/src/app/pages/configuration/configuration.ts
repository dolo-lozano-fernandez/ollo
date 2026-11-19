import { Component, inject, signal } from '@angular/core';
import { ReadingsService } from '../../services/readingService';
import { rxResource } from '@angular/core/rxjs-interop';
import { Loading } from '../../components/loading/loading';
import { DecimalPipe } from '@angular/common';
import { SENSOR_TYPE_LABELS } from '../../models/sensor-type-labels';
import { Sensor } from '../../models/sensor-model';
import { EditLimitsDialog } from '../../components/edit-limits-dialog/edit-limits-dialog';
import { UpdateSensorLimits } from '../../models/update-sensor-limits.model';
@Component({
  imports: [Loading, DecimalPipe, EditLimitsDialog],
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

  sensorTypeLabels = SENSOR_TYPE_LABELS;

  editingSensor = signal<Sensor | null>(null);
  saveError = signal<string | null>(null);

  onCancel() {
    this.editingSensor.set(null);
    this.saveError.set(null);
  }

  onSave(limits: UpdateSensorLimits) {
    this.readingService.updateLimits(this.editingSensor()!.id, limits).subscribe({
      next: () => {
        this.sensorsResource.reload();
        this.onCancel();
      },
      error: (err) => {
        this.saveError.set(err.error.message);
      },
    });
  }
}
