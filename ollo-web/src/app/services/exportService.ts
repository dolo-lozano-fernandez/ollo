import { Injectable } from '@angular/core';
import { AlarmHistory } from '../models/alarm-history.model';

@Injectable({ providedIn: 'root' })
export class ExportService {
  exportCSV(alarmHistory: AlarmHistory[]): void {
    const csv: string[] = [];
    const header = [
      'Sensor',
      'Tag',
      'Tipo de límite',
      'Prioridad',
      'Mensaje',
      'Valor disparado',
      'Valor límite',
      'Disparada en',
      'Resuelta en',
      'Reconocida en',
      'Reconocida por',
      'Comentario',
    ]
      .map((value) => `"${value.replace(/"/g, '""')}"`)
      .join(',');

    csv.push(header);

    alarmHistory.forEach((alarm) => {
      const row = [
        alarm.sensorName,
        alarm.tag,
        alarm.limitType,
        alarm.priority,
        alarm.message,
        alarm.triggerValue + ' ' + alarm.unit,
        alarm.limitValue + ' ' + alarm.unit,
        alarm.raisedAt,
        alarm.clearedAt ?? '',
        alarm.acknowledgedAt ?? '',
        alarm.acknowledgedBy ?? '',
        alarm.ackComment ?? '',
      ]
        .map((value) => `"${value.replace(/"/g, '""')}"`)
        .join(',');

      csv.push(row);
    });

    const content = csv.join('\n');

    const blob = new Blob(['\uFEFF' + content], { type: 'text/csv:charset=utf8;' });

    const url = URL.createObjectURL(blob);
    const link = document.createElement('a');
    link.href = url;
    link.download = 'historico-alarmas.csv';
    link.click();

    URL.revokeObjectURL(url);
  }
}
