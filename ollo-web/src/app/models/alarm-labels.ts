import { AlarmPriority, PendingAlarmState } from "./pending-alarm.model";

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
