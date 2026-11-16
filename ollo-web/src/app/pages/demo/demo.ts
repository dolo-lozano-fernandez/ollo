import { Component, inject } from '@angular/core';
import { DemoService } from '../../services/demoService';

@Component({
  imports: [],
  selector: 'app-demo',
  styleUrl: './demo.css',
  templateUrl: './demo.html',
})
export class Demo {


  demoService = inject(DemoService)

  runScenario(scenario:string){
    this.demoService.triggerScenario(scenario).subscribe()
  }

}
