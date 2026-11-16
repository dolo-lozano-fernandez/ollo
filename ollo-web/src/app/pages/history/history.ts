import { Component, inject, signal, OnInit } from '@angular/core';
import { AlarmService } from '../../services/alarmsService';
import { AlarmHistory } from '../../models/alarm-history.model';
import { DatePipe } from '@angular/common';

@Component({
  imports: [DatePipe],
  selector: 'app-history',
  styleUrl: './history.css',
  templateUrl: './history.html',
})
export class History implements OnInit {
  alarmService = inject(AlarmService);

  alarms = signal<AlarmHistory[]>([]);

  ngOnInit(): void {
    this.alarmService.getHistory('2026-11-16T00:00:00Z', '2026-11-16T23:59:59Z').subscribe({
      next: (alarmsList) => {
        this.alarms.set(alarmsList);
        console.log(alarmsList);
      },
    });
  }
}
