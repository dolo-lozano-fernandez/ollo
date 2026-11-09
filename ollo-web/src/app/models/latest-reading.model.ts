export type SensorType = 'TEMPERATURE' | 'PRESSURE' | 'FLOW' | 'TIME';
export type SensorSource = 'MEASURED' | 'CALCULATED';
export type ReadingQuality = 'GOOD' | 'UNCERTAIN' | 'BAD';
export type AlarmState = 'NORMAL' | 'LOW' | 'LOW_LOW' | 'HIGH' | 'HIGH_HIGH';

export interface LatestReading {
  sensorId: number;
  tag: string;
  name: string;
  type: SensorType;
  source: SensorSource;
  unit: string;
  deviceCode: string;
  online: boolean;
  measuredValue: number | null;
  quality: ReadingQuality | null;
  measuredAt: string | null;
  alarmState: AlarmState | null;
}
