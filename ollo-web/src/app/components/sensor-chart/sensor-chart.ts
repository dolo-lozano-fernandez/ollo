import { Component, computed, input } from '@angular/core';
import { ReadingPoint } from '../../models/reading-point.model';
import { NgxEchartsDirective } from 'ngx-echarts';
import { map } from 'rxjs';
import { Sensor } from '../../models/sensor-model';

@Component({
  imports: [NgxEchartsDirective],
  selector: 'app-sensor-chart',
  styleUrl: './sensor-chart.css',
  templateUrl: './sensor-chart.html',
})
export class SensorChart {
  readings = input.required<ReadingPoint[]>();

  sensor = input<Sensor | undefined>(undefined);

  showLimits = input<boolean>(true);

  chartOptions = computed(() => {
    const data = this.readings().map((reading) => [reading.measuredAt, reading.measuredValue]);

    const sensor = this.sensor();
    const styles = getComputedStyle(document.documentElement);
    const RED = styles.getPropertyValue('--color-error').trim();
    const ORANGE = styles.getPropertyValue('--color-warning').trim();

    const limitLines = [
      { yAxis: sensor?.limitLl, name: 'LL', lineStyle: { color: RED } },
      { yAxis: sensor?.limitL, name: 'L', lineStyle: { color: ORANGE } },
      { yAxis: sensor?.limitH, name: 'H', lineStyle: { color: ORANGE } },
      { yAxis: sensor?.limitHh, name: 'HH', lineStyle: { color: RED } },
    ].filter((line) => line.yAxis != null);

    const values = [
      ...this.readings().map((reading) => reading.measuredValue),
      ...limitLines.map((line) => line.yAxis as number),
    ];
    const min = Math.min(...values);
    const max = Math.max(...values);

    const markLineData = this.showLimits() ? limitLines : [];

    return {
      xAxis: { type: 'time' },
      yAxis: { type: 'value', min: min - 1, max: max + 1 },
      animation: false,
      series: [
        {
          type: 'line',
          data: data,
          markLine: { symbol: 'none', label: { formatter: '{b}' }, data: markLineData },
        },
      ],
    };
  });
}
