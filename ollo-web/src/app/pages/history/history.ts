import { Component, inject, signal, OnInit } from '@angular/core';
import { AlarmService } from '../../services/alarmsService';
import { AlarmHistory } from '../../models/alarm-history.model';
import { DatePipe } from '@angular/common';
import { ALARM_PRIORITY_BADGES, ALARM_PRIORITY_LABELS } from '../../models/alarm-labels.model';

@Component({
  imports: [DatePipe],
  selector: 'app-history',
  styleUrl: './history.css',
  templateUrl: './history.html',
})
export class History implements OnInit {
  alarmService = inject(AlarmService);

  alarms = signal<AlarmHistory[]>([]);
  from = signal<string>('2026-11-16');
  to = signal<string>('2026-11-16');

  priorityBadges = ALARM_PRIORITY_BADGES;
  priorityLabels = ALARM_PRIORITY_LABELS;

  ngOnInit(): void {
    this.loadHistory();
  }

  loadHistory() {
    this.alarmService.getHistory(this.from()+'T00:00:00Z', this.to()+'T23:59:59Z').subscribe({
      next: (alarmsList) => {
        this.alarms.set(alarmsList);
        console.log(alarmsList);
      },
    });
  }
}
