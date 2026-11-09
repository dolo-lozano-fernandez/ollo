import { Component, inject } from '@angular/core';
import { AlarmService } from '../../services/alarmsService';
import { toSignal } from '@angular/core/rxjs-interop';
import { switchMap, timer } from 'rxjs';
import { PendingAlarm } from '../../models/pending-alarm.model';
import { DatePipe, DecimalPipe } from '@angular/common';
import { ALARM_PRIORITY_BADGES, ALARM_PRIORITY_LABELS, ALARM_STATE_LABELS } from '../../models/alarm-labels';

@Component({
  imports: [DatePipe,DecimalPipe],
  selector: 'app-alarms',
  styleUrl: './alarms.css',
  templateUrl: './alarms.html',
})
export class Alarms {

  private alarmService = inject(AlarmService);

  alarms = toSignal(timer(0,3000).pipe(switchMap(()=>this.alarmService.getPending())),{
    initialValue : [] as PendingAlarm []
  })


  protected readonly stateLabels = ALARM_STATE_LABELS;
  protected readonly priorityLabels = ALARM_PRIORITY_LABELS;
  protected readonly priorityBadges = ALARM_PRIORITY_BADGES;


}
