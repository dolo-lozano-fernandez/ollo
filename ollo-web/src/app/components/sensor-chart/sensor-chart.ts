import { Component, computed, input } from '@angular/core';
import { NgxEchartsDirective } from 'ngx-echarts';
import { SensorSeries } from '../../models/sensor-series.model';
import { Sensor } from '../../models/sensor-model';

@Component({
  imports: [NgxEchartsDirective],
  selector: 'app-sensor-chart',
  styleUrl: './sensor-chart.css',
  templateUrl: './sensor-chart.html',
})
export class SensorChart {
  series = input.required<SensorSeries[]>();
  sensors = input<Sensor[]>([]);
  showLimits = input<boolean>(true);

  chartOptions = computed(() => {
    const series = this.series();
    const sensors = this.sensors();

    const styles = getComputedStyle(document.documentElement);
    const RED = styles.getPropertyValue('--color-error').trim();
    const ORANGE = styles.getPropertyValue('--color-warning').trim();

    // Unidades distintas, en orden de aparición. Cada unidad será un eje Y.
    const units: string[] = [];
    for (const sensorSeries of series) {
      const sensor = sensors.find((s) => s.tag === sensorSeries.tag);
      const unit = sensor?.unit ?? '';
      if (!units.includes(unit)) {
        units.push(unit);
      }
    }

    // Un eje Y por unidad, todos a la izquierda y separados hacia fuera.
    // Solo el primero dibuja la rejilla, para no cargar la gráfica.
    const yAxis = units.map((unit, index) => ({
      type: 'value',
      name: unit,
      position: 'left',
      offset: index * 60,
      splitLine: { show: index === 0 },
      min: undefined as number | undefined,
      max: undefined as number | undefined,
    }));

    // Una serie por sensor. Cada una apunta al eje de su unidad.
    const echartsSeries = series.map((sensorSeries) => {
      const sensor = sensors.find((s) => s.tag === sensorSeries.tag);
      const unit = sensor?.unit ?? '';

      const base = {
        type: 'line',
        name: sensorSeries.tag,
        showSymbol: false,
        lineStyle: { width: 2 },
        yAxisIndex: units.indexOf(unit),
        data: sensorSeries.points.map((point) => [point.measuredAt, point.measuredValue]),
      };

      // Límites: solo cuando hay un único sensor seleccionado.
      if (series.length === 1 && this.showLimits() && sensor) {
        const limitLines = [
          { yAxis: sensor.limitLl, name: 'LL', lineStyle: { color: RED } },
          { yAxis: sensor.limitL, name: 'L', lineStyle: { color: ORANGE } },
          { yAxis: sensor.limitH, name: 'H', lineStyle: { color: ORANGE } },
          { yAxis: sensor.limitHh, name: 'HH', lineStyle: { color: RED } },
        ].filter((line) => line.yAxis != null);

        // El eje se estira para que entren las lecturas y los cuatro límites.
        const values = [
          ...sensorSeries.points.map((point) => point.measuredValue),
          ...limitLines.map((line) => line.yAxis as number),
        ];
        yAxis[0].min = Math.min(...values) - 1;
        yAxis[0].max = Math.max(...values) + 1;

        return {
          ...base,
          markLine: { symbol: 'none', label: { formatter: '{b}' }, data: limitLines },
        };
      }

      return base;
    });

    return {
      tooltip: { trigger: 'axis' },
      legend: { top: 0 },
      grid: { top: 48, left: units.length * 60 },
      xAxis: { type: 'time' },
      yAxis: yAxis,
      animation: false,
      dataZoom: [{ type: 'inside', xAxisIndex: 0 }],
      series: echartsSeries,
    };
  });
}
