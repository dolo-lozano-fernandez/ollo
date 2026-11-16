import { ReadingQuality } from "./latest-reading.model";

export interface ReadingPoint{
  measuredAt:string,
  measuredValue:number,
  quality:ReadingQuality
}
