import { Component, input } from '@angular/core';
import { LatestReading } from '../../models/latest-reading.model';

@Component({
  imports: [],
  selector: 'app-variable-card',
  styleUrl: './variable-card.css',
  templateUrl: './variable-card.html',
})
export class VariableCard {

reading = input.required<LatestReading>();
}
