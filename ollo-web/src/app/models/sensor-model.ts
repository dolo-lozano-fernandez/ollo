export interface Sensor {
  tag: string;
  unit: string;
  name: string;
  limitLl: number | null;
  limitL: number | null;
  limitH: number | null;
  limitHh: number | null;
}
