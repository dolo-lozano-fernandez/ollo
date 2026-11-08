export type LimitType = "LL" | "L" | "H" | "HH";
export type AlarmPriority = "LOW" | "MEDIUM" | "HIGH" | "CRITICAL";
export type PendingAlarmState =
  | "ACTIVE_UNACKNOWLEDGED"
  | "ACTIVE_ACKNOWLEDGED"
  | "CLEARED_UNACKNOWLEDGED";

export interface PendingAlarm {
  acknowledgedAt: string | null;
  clearedAt: string | null;
  id: number;
  limitType: LimitType;
  limitValue: number;
  message: string;
  priority: AlarmPriority;
  raisedAt: string;
  sensorName: string;
  state: PendingAlarmState;
  tag: string;
  triggerValue: number;
  unit: string;
}
