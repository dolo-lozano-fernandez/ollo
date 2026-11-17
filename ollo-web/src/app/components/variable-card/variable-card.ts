import { Component, computed, input } from '@angular/core';
import { LatestReading } from '../../models/latest-reading.model';
import {
  ALARM_ZONE_CARD_CLASSES,
  ALARM_ZONE_LABELS,
  ALARM_ZONE_BADGES,
} from '../../models/alarm-labels.model';
import { DecimalPipe } from '@angular/common';

@Component({
  imports: [DecimalPipe],
  selector: 'app-variable-card',
  styleUrl: './variable-card.css',
  templateUrl: './variable-card.html',
})
export class VariableCard {
  reading = input.required<LatestReading>();

  protected readonly isReliable = computed(() => this.reading().quality === 'GOOD');

  protected readonly alertState = computed(() => {
    const alarmState = this.reading().alarmState;
    if (!this.isReliable() || alarmState === null || alarmState === 'NORMAL') {
      return null;
    }
    return alarmState;
  });

  protected readonly zoneCardClasses = ALARM_ZONE_CARD_CLASSES;
  protected readonly alarmZoneLabels = ALARM_ZONE_LABELS;
  protected readonly alarmZoneBadges = ALARM_ZONE_BADGES;
}
