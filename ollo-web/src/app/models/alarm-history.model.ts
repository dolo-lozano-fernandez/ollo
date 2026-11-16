import { AlarmPriority } from "./pending-alarm.model";

export type LimitType = 'LL' | 'L' | 'H' | 'HH';

export interface AlarmHistory {
  sensorName: string;
  unit: string;
  limitType: LimitType;
  priority: AlarmPriority;
  message: string;
  triggerValue: number;
  limitValue: number;
  raisedAt: string;
  clearedAt: string | null;
  acknowledgedAt: string | null;
  acknowledgedBy: string | null;
  ackComment: string | null;
  tag: string;
}
