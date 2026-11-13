import { Component, input, output } from '@angular/core';
import { PendingAlarm } from '../../models/pending-alarm.model';
import { DecimalPipe } from '@angular/common';

@Component({
  imports: [DecimalPipe],
  selector: 'app-acknowledge-dialog',
  styleUrl: './acknowledge-dialog.css',
  templateUrl: './acknowledge-dialog.html',
})
export class AcknowledgeDialog {
  alarm = input.required<PendingAlarm>();
  confirmed = output<string>();
  cancelled = output<void>();
}
