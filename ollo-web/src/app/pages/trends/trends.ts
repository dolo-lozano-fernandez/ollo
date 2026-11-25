import { Component, computed, inject, OnDestroy, OnInit, signal } from '@angular/core';
import { ReadingsService } from '../../services/readingService';
import { SensorChart } from '../../components/sensor-chart/sensor-chart';
import { Loading } from '../../components/loading/loading';
import { delay, forkJoin, map, filter } from 'rxjs';
import { Sensor } from '../../models/sensor-model';
import { SensorSeries } from '../../models/sensor-series.model';

@Component({
  imports: [SensorChart, Loading],
  selector: 'app-trends',
  styleUrl: './trends.css',
  templateUrl: './trends.html',
})
export class Trends implements OnInit, OnDestroy {
  readingService = inject(ReadingsService);
  readings = signal<SensorSeries[]>([]);
  sensors = signal<Sensor[]>([]);

  selectedTags = signal<string[]>([]);
  range = signal<string>('1');

  loading = signal<boolean>(false);

  selectedSensors = computed(() => this.sensors().filter((sensor) => this.selectedTags().includes(sensor.tag)));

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

    let request = forkJoin(this.selectedTags().map((tag)=>this.readingService.getHistory(tag,from,to).pipe(map((points)=>({tag,points})))))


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

  toggleSensor(sensorTag: string) {
    if(this.selectedTags().includes(sensorTag)){
      if(this.selectedTags().length === 1){
        return;
      }
      this.selectedTags.update((tags)=>tags.filter((tag)=>tag!==sensorTag))
    }else{

      this.selectedTags.update((tags)=>[...tags,sensorTag])
    }
    this.loadHistory();
  }

  onDateChange(graphRange: string) {
    this.range.set(graphRange);
    this.loadHistory();
  }
}
