import { Component, computed, inject, signal } from '@angular/core';
import { AlarmService } from '../../services/alarmsService';
import { toSignal } from '@angular/core/rxjs-interop';
import { filter, switchMap, timer } from 'rxjs';
import { AlarmPriority, PendingAlarm } from '../../models/pending-alarm.model';
import { DatePipe, DecimalPipe } from '@angular/common';
import {
  ALARM_PRIORITY_BADGES,
  ALARM_PRIORITY_LABELS,
  ALARM_STATE_LABELS,
} from '../../models/alarm-labels';
import { StatCard } from '../../components/stat-card/stat-card';
import { AlarmDetail } from '../../components/alarm-detail/alarm-detail';

@Component({
  imports: [DatePipe, DecimalPipe, StatCard, AlarmDetail],
  selector: 'app-alarms',
  styleUrl: './alarms.css',
  templateUrl: './alarms.html',
})
export class Alarms {
  private alarmService = inject(AlarmService);

  alarms = toSignal(timer(0, 3000).pipe(switchMap(() => this.alarmService.getPending())), {
    initialValue: [] as PendingAlarm[],
  });

  activeCount = computed(
    () =>
      this.alarms().filter((alarm) => {
        return alarm.state === 'ACTIVE_ACKNOWLEDGED' || alarm.state === 'ACTIVE_UNACKNOWLEDGED';
      }).length,
  );

  unacknowledgedCount = computed(
    () =>
      this.alarms().filter((alarm) => {
        return alarm.state === 'ACTIVE_UNACKNOWLEDGED' || alarm.state === 'CLEARED_UNACKNOWLEDGED';
      }).length,
  );

  protected readonly stateLabels = ALARM_STATE_LABELS;
  protected readonly priorityLabels = ALARM_PRIORITY_LABELS;
  protected readonly priorityBadges = ALARM_PRIORITY_BADGES;

  selectedId = signal<number | null>(null);

  selectedAlarm = computed(() => this.alarms().find((alarm) => alarm.id === this.selectedId()));

  onAcknowledge(id: number) {
    this.alarmService.acknowledge(id).subscribe();
  }

  selectAlarm(id: number) {
    this.selectedId.set(id);
  }

  variableFilter = signal('ALL');
  priorityFilter = signal<AlarmPriority | 'ALL'>('ALL');

  filteredAlarms = computed(() =>
    this.alarms().filter(
      (alarm) =>
        (this.variableFilter() === 'ALL' || alarm.tag === this.variableFilter()) &&
        (this.priorityFilter() === 'ALL' || alarm.priority === this.priorityFilter()),
    ),
  );

  variableOptions = computed(() => [...new Set(this.alarms().map((alarm) => alarm.tag))].sort());

onPriorityChange(value: string) {
  this.priorityFilter.set(value as AlarmPriority | 'ALL');
}

}
