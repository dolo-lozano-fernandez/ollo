import { Component, inject, OnInit, signal } from '@angular/core';
import { EventLogService } from '../../services/eventLogService';
import { EventLog } from '../../models/eventLog.model';
import { DatePipe } from '@angular/common';
import { rxResource } from '@angular/core/rxjs-interop';
import { Loading } from '../../components/loading/loading';
import { EVENT_TYPE_LABELS } from '../../models/event-labels';

@Component({
  imports: [DatePipe,Loading],
  selector: 'app-audit-log',
  styleUrl: './audit-log.css',
  templateUrl: './audit-log.html',
})
export class AuditLog {
  eventLogService = inject(EventLogService);



  eventsResource = rxResource({
  stream: () => this.eventLogService.getEvents(),
  defaultValue: [] as EventLog[],
});

eventTypeLabels = EVENT_TYPE_LABELS;
}
