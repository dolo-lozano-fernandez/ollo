import { Component, computed, input } from '@angular/core';
import { NgxEchartsDirective } from 'ngx-echarts';

@Component({
  imports: [NgxEchartsDirective],
  selector: 'app-gauge',
  styleUrl: './gauge.css',
  templateUrl: './gauge.html',
})
export class Gauge {
  value = input.required<number>();
  max = input.required<number>();
  min = input<number>(0);
  unit = input<string>('');
  label = input<string>('');
  reliable = input<boolean>(true);
  state = input<string | null>(null);

  color = computed(() => {
    const styles = getComputedStyle(document.documentElement);

    if (!this.reliable()) {
      return styles.getPropertyValue('--color-base-content');
    }

    switch (this.state()) {
      case 'LOW_LOW':
        return styles.getPropertyValue('--color-error');
      case 'HIGH_HIGH':
        return styles.getPropertyValue('--color-error');
      case 'LOW':
        return styles.getPropertyValue('--color-warning');
      case 'HIGH':
        return styles.getPropertyValue('--color-warning');
      default:
        return styles.getPropertyValue('--color-primary');
    }
  });

  chartOptions = computed(() => ({
    series: [
      {
        type: 'gauge',
        min: this.min(),
        max: this.max(),
        progress: { show: true, itemStyle: { color: this.color() } },
        pointer: { itemStyle: { color: this.color() }, show: this.reliable() },
        detail: {
          formatter: this.reliable() ? `{value} ${this.unit()}` : 'sin datos',
          offsetCenter: [0, '70%'],
          fontSize: 18,
          color: this.color(),
        },
        title: {
          offsetCenter: [0, '88%'],
          fontSize: 11,
        },
        data: [{ value: this.value(), name: this.label() }],
      },
    ],
  }));
}
