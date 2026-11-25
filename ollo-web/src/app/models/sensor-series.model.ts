import { ReadingPoint } from "./reading-point.model";

export interface SensorSeries{
  tag:string,
  points:ReadingPoint[]
}
