import { AlarmPriority, PendingAlarmState } from "./pending-alarm.model";
import { AlarmState } from './latest-reading.model';


export const ALARM_STATE_LABELS:Record<PendingAlarmState, string>={
  ACTIVE_UNACKNOWLEDGED: 'Activa · sin reconocer',
  ACTIVE_ACKNOWLEDGED: 'Activa · reconocida',
  CLEARED_UNACKNOWLEDGED: 'Finalizada · sin reconocer',
}

export const ALARM_PRIORITY_LABELS: Record<AlarmPriority, string> = {
  CRITICAL: 'Crítica',
  HIGH: 'Alta',
  MEDIUM: 'Media',
  LOW: 'Baja',
};

export const ALARM_PRIORITY_BADGES: Record<AlarmPriority, string> = {
  CRITICAL: 'badge-error',
  HIGH: 'bg-orange-500 border-orange-500 text-black',
  MEDIUM: 'badge-warning',
  LOW: 'badge-neutral',
};



export const ALARM_ZONE_LABELS: Record<AlarmState, string> = {
  NORMAL: 'Normal',
  LOW: 'Aviso L',
  HIGH: 'Aviso H',
  LOW_LOW: 'Alarma LL',
  HIGH_HIGH: 'Alarma HH',
};

export const ALARM_ZONE_CARD_CLASSES: Record<AlarmState, string> = {
  NORMAL: 'border-base-300 bg-base-200',
  LOW: 'border-warning bg-warning/10',
  HIGH: 'border-warning bg-warning/10',
  LOW_LOW: 'border-error bg-error/10',
  HIGH_HIGH: 'border-error bg-error/10',
};

export const ALARM_ZONE_BADGES: Record<AlarmState, string> = {
  NORMAL: 'badge-ghost',
  LOW: 'badge-warning',
  HIGH: 'badge-warning',
  LOW_LOW: 'badge-error',
  HIGH_HIGH: 'badge-error',
};

export const ALARM_ZONE_FILL: Record<AlarmState, string> = {
  NORMAL: 'fill-base-content',
  LOW: 'fill-warning',
  HIGH: 'fill-warning',
  LOW_LOW: 'fill-error',
  HIGH_HIGH: 'fill-error',
};
