import { LatestReading } from '../models/latest-reading.model';

// Test data: one card per state, to style Inicio without the API
export const MOCK_LATEST_READINGS: LatestReading[] = [
  { sensorId: 1, tag: 'TT-101', name: 'Holding tube outlet temperature', type: 'TEMPERATURE', source: 'MEASURED',
    unit: '°C', deviceCode: 'esp32-htst-01', online: true,
    measuredValue: 72.3, quality: 'GOOD', measuredAt: '2026-11-09T13:50:00Z', alarmState: 'LOW' },
  { sensorId: 2, tag: 'PT-101', name: 'Product discharge pressure', type: 'PRESSURE', source: 'MEASURED',
    unit: 'bar', deviceCode: 'esp32-htst-01', online: true,
    measuredValue: 3.0, quality: 'GOOD', measuredAt: '2026-11-09T13:50:00Z', alarmState: 'NORMAL' },
  { sensorId: 3, tag: 'FT-101', name: 'Product flow rate', type: 'FLOW', source: 'MEASURED',
    unit: 'L/min', deviceCode: 'esp32-htst-01', online: true,
    measuredValue: 24.2, quality: 'GOOD', measuredAt: '2026-11-09T13:50:00Z', alarmState: 'HIGH' },
  { sensorId: 4, tag: 'RT-101', name: 'Holding time in the holding tube', type: 'TIME', source: 'CALCULATED',
    unit: 's', deviceCode: 'esp32-htst-01', online: true,
    measuredValue: 15.6, quality: 'GOOD', measuredAt: '2026-11-09T13:50:00Z', alarmState: 'LOW' },
  { sensorId: 5, tag: 'TT-102', name: 'Mock · low-low alarm', type: 'TEMPERATURE', source: 'MEASURED',
    unit: '°C', deviceCode: 'esp32-htst-01', online: true,
    measuredValue: 71.6, quality: 'GOOD', measuredAt: '2026-11-09T13:50:00Z', alarmState: 'LOW_LOW' },
  { sensorId: 6, tag: 'PT-102', name: 'Mock · high-high alarm', type: 'PRESSURE', source: 'MEASURED',
    unit: 'bar', deviceCode: 'esp32-htst-01', online: true,
    measuredValue: 4.1, quality: 'GOOD', measuredAt: '2026-11-09T13:50:00Z', alarmState: 'HIGH_HIGH' },
  { sensorId: 7, tag: 'TT-103', name: 'Mock · faulty sensor (-127)', type: 'TEMPERATURE', source: 'MEASURED',
    unit: '°C', deviceCode: 'esp32-htst-01', online: true,
    measuredValue: -127, quality: 'BAD', measuredAt: '2026-11-09T13:50:00Z', alarmState: null },
  { sensorId: 8, tag: 'FT-102', name: 'Mock · no reading yet', type: 'FLOW', source: 'MEASURED',
    unit: 'L/min', deviceCode: 'esp32-htst-01', online: true,
    measuredValue: null, quality: null, measuredAt: null, alarmState: null },
];
