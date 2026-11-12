import { Component, computed, input } from '@angular/core';

export type StatTone = 'neutral' | 'warning' | 'error';

const STAT_TONE_CLASSES:Record<StatTone,string> ={
  neutral : 'border-base-300 bg-base-200',
  warning: 'border-warning bg-warning/10 text-warning',
  error: 'border-error bg-error/10 text-error'
}

@Component({
  imports: [],
  selector: 'app-stat-card',
  styleUrl: './stat-card.css',
  templateUrl: './stat-card.html',
})
export class StatCard {
  title = input.required<string>();
  value = input.required<number | null>();
  unit = input<string>('');
  tone = input<StatTone>('neutral');


  toneClasses = computed(()=>STAT_TONE_CLASSES[this.tone()])
}


