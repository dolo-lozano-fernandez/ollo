export type EventType =
  | 'USER_LOGIN'
  | 'USER_CREATED'
  | 'ALARM_RAISED'
  | 'ALARM_ACKNOWLEDGED'
  | 'ALARM_CLEARED'
  | 'DEVICE_STATE_CHANGE'
  | 'SYSTEM_CONFIG_CHANGE'
  | 'USER_DEACTIVATED';

export interface EventLog {
  id: number;
  occurredAt: string;
  eventType: EventType;
  description: string;
  username: string | null;
  deviceName: string | null;
}
