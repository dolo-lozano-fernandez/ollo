import { Component, computed, inject, OnDestroy, OnInit, signal } from '@angular/core';
import { ReadingsService } from '../../services/readingService';
import { ReadingPoint } from '../../models/reading-point.model';
import { SensorChart } from '../../components/sensor-chart/sensor-chart';
import { Loading } from '../../components/loading/loading';
import { delay, map } from 'rxjs';
import { Sensor } from '../../models/sensor-model';

@Component({
  imports: [SensorChart, Loading],
  selector: 'app-trends',
  styleUrl: './trends.css',
  templateUrl: './trends.html',
})
export class Trends implements OnInit, OnDestroy {
  readingService = inject(ReadingsService);
  readings = signal<ReadingPoint[]>([]);
  sensors = signal<Sensor[]>([]);

  tag = signal('TT-101');
  range = signal<string>('1');

  loading = signal<boolean>(false);

  currentSensor = computed(() => this.sensors().find((sensor) => sensor.tag === this.tag()));

  showLimits = signal<boolean>(true);

  private refreshTimer?: ReturnType<typeof setInterval>;

  ngOnInit(): void {
    this.loadHistory();
    this.refreshTimer = setInterval(() => this.loadHistory(false), 1000);
    this.readingService.getSensors().subscribe({
      next: (sensorList) => {
        this.sensors.set(sensorList);
      },
    });
  }

  ngOnDestroy(): void {
    clearInterval(this.refreshTimer);
  }

  loadHistory(showSpinner = true) {
    const to = new Date().toISOString();
    const from = new Date(Date.now() - Number(this.range()) * 60 * 1000).toISOString();
    let request = this.readingService.getHistory(this.tag(), from, to);

    if (showSpinner) {
      request = request.pipe(delay(1500));
      this.loading.set(true);
    }
    
    request.subscribe({
      next: (points) => {
        this.readings.set(points);
        if (showSpinner) {
          this.loading.set(false);
        }
      },
      error: () => {
        if (showSpinner) {
          this.loading.set(false);
        }
      },
    });
  }

  onSensorChange(sensorTag: string) {
    this.tag.set(sensorTag);
    this.loadHistory();
  }

  onDateChange(graphRange: string) {
    this.range.set(graphRange);
    this.loadHistory();
  }
}
