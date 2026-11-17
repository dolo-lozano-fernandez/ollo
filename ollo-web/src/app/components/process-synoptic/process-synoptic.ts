import { Component, computed, input } from '@angular/core';
import { LatestReading } from '../../models/latest-reading.model';
import { ALARM_ZONE_FILL } from '../../models/alarm-labels.model';
import { DecimalPipe } from '@angular/common';

@Component({
  imports: [DecimalPipe],
  selector: 'app-process-synoptic',
  styleUrl: './process-synoptic.css',
  templateUrl: './process-synoptic.html',
})
export class ProcessSynoptic {
  readings = input.required<LatestReading[]>();

  readingByTag = computed(() => {
    const map = new Map<string, LatestReading>();
    for (const reading of this.readings()) {
      map.set(reading.tag, reading);
    }
    return map;
  });

  private readonly alarm_zone_fill = ALARM_ZONE_FILL;
}
