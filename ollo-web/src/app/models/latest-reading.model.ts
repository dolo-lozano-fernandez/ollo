export type SensorType = 'TEMPERATURE' | 'PRESSURE' | 'FLOW' | 'TIME';
export type SensorSource = 'MEASURED' | 'CALCULATED';
export type ReadingQuality = 'GOOD' | 'UNCERTAIN' | 'BAD';

export interface LatestReading {
  sensorId: number;
  tag: string;
  name: string;
  type: SensorType;
  source: SensorSource;
  unit: string;
  deviceCode: string;
  online: boolean;
  measuredValue: number;
  quality: ReadingQuality;
  measuredAt: string;
}
