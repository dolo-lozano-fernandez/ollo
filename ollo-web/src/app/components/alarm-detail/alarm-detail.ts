import { Component, computed, input, output } from '@angular/core';
import { PendingAlarm } from '../../models/pending-alarm.model';
import {
  ALARM_PRIORITY_BADGES,
  ALARM_PRIORITY_LABELS,
  ALARM_STATE_LABELS,
} from '../../models/alarm-labels.model';
import { DatePipe, DecimalPipe } from '@angular/common';
import { ALARM_HELP } from '../../models/alarm-help.model';

@Component({
  imports: [DatePipe, DecimalPipe],
  selector: 'app-alarm-detail',
  styleUrl: './alarm-detail.css',
  templateUrl: './alarm-detail.html',
})
export class AlarmDetail {
  protected readonly priorityLabels = ALARM_PRIORITY_LABELS;
  protected readonly priorityBadges = ALARM_PRIORITY_BADGES;
  protected readonly stateLabels = ALARM_STATE_LABELS;

  alarm = input.required<PendingAlarm>();
  acknowledge = output<number>();

  acknowledgeAlarm() {
    this.acknowledge.emit(this.alarm().id);
  }

  help = computed(() => {
    const alarm = this.alarm();
    const direction = alarm.limitType.startsWith('L') ? 'LOW' : 'HIGH';
    return ALARM_HELP[`${alarm.tag}_${direction}`];
  });
}
