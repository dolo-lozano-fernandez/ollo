import { Component, computed, inject, input } from '@angular/core';
import { DemoService } from '../../services/demoService';
import { Scenario } from '../../models/scenario.model';
import { ScenarioCard } from '../../components/scenario-card/scenario-card';
import { ReadingsService } from '../../services/readingService';
import { catchError, EMPTY, switchMap, timer } from 'rxjs';
import { toSignal } from '@angular/core/rxjs-interop';
import { LatestReading } from '../../models/latest-reading.model';
import { VariableCard } from '../../components/variable-card/variable-card';
import { Gauge } from '../../components/gauge/gauge';

@Component({
  imports: [ScenarioCard, Gauge],
  selector: 'app-demo',
  styleUrl: './demo.css',
  templateUrl: './demo.html',
})
export class Demo {
  demoService = inject(DemoService);
  readingsService = inject(ReadingsService);

  runScenario(scenario: string) {
    this.demoService.triggerScenario(scenario).subscribe();
  }

  readings = toSignal(
    timer(0, 1000).pipe(
      switchMap(() => this.readingsService.getLatest().pipe(catchError(() => EMPTY))),
    ),
    { initialValue: [] as LatestReading[] },
  );

  pressure = computed(() => this.readings().find((r) => r.tag === 'PT-101'));
  flow = computed(() => this.readings().find((r) => r.tag === 'FT-101'));
  temperature = computed(() => this.readings().find((r) => r.tag === 'TT-101'));
  time = computed(() => this.readings().find((r) => r.tag === 'RT-101'));

  commandSteps = ['Botón', 'API', 'MQTT', 'Simulador'];
  responseSteps = ['Lecturas', 'Alarmas', 'Pantalla'];
  scenarios: Scenario[] = [
    {
      key: 'NORMAL',
      title: 'Normal',
      description: 'La planta vuelve a sus valores de trabajo y se apagan las alarmas.',
      change: 'Todos los sensores vuelven a su valor normal',
      alarms: [],
    },
    {
      key: 'LOW_TEMPERATURE',
      title: 'Temperatura baja',
      description: 'La temperatura de pasteurización cae por debajo del mínimo de seguridad.',
      change: 'TT-101 baja a 71,5 °C',
      alarms: ['TT-101 LL'],
    },
    {
      key: 'HIGH_FLOW',
      title: 'Caudal alto',
      description: 'El caudal sube y el tiempo de retención cae por debajo del mínimo legal.',
      change: 'FT-101 sube a 27 L/min y RT-101 baja a ≈ 13,9 s',
      alarms: ['FT-101 HH', 'RT-101 LL'],
    },
    {
      key: 'HIGH_PRESSURE',
      title: 'Presión alta',
      description: 'La presión de descarga se dispara y arrastra a la temperatura y al caudal.',
      change: 'PT-101 sube a 4,5 bar; arrastra TT-101 y FT-101',
      alarms: ['PT-101 HH', 'TT-101 H', 'FT-101 H', 'RT-101 L'],
    },
    {
      key: 'SENSOR_FAULT',
      title: 'Sensor averiado',
      description: 'La sonda de temperatura se desconecta y manda un valor imposible.',
      change: 'TT-101 → −127 (sin dato fiable)',
      alarms: [],
    },
  ];
}
