import { EventType } from './eventLog.model';

export const EVENT_TYPE_LABELS: Record<EventType, string> = {
  USER_LOGIN: 'Inicio de sesión',
  USER_CREATED: 'Usuario creado',
  ALARM_RAISED: 'Alarma disparada',
  ALARM_ACKNOWLEDGED: 'Alarma reconocida',
  ALARM_CLEARED: 'Alarma despejada',
  DEVICE_STATE_CHANGE: 'Cambio de comunicación',
  SYSTEM_CONFIG_CHANGE: 'Cambio de configuración',
  USER_DEACTIVATED: 'Usuario desactivado',
};
