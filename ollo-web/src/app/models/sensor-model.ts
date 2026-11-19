export interface Sensor {
  id: number;
  tag: string;
  name: string;
  type: string;
  source: string;
  unit: string;
  deviceName: string;
  rangeMin: number;
  rangeMax: number;
  limitLl: number | null;
  limitL: number | null;
  limitH: number | null;
  limitHh: number | null;
  active: boolean;
}
