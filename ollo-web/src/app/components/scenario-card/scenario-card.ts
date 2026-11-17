import { Component, input, output } from '@angular/core';
import { Scenario } from '../../models/scenario.model';

@Component({
  imports: [],
  selector: 'app-scenario-card',
  styleUrl: './scenario-card.css',
  templateUrl: './scenario-card.html',
})
export class ScenarioCard {
  scenario = input.required<Scenario>();
  run= output<string>();
}
