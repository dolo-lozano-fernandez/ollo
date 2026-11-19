import { Component, inject, input, OnInit, output, signal } from '@angular/core';
import { Sensor } from '../../models/sensor-model';
import { UpdateSensorLimits } from '../../models/update-sensor-limits.model';
import { FormBuilder, ReactiveFormsModule } from '@angular/forms';

@Component({
  imports: [ReactiveFormsModule],
  selector: 'app-edit-limits-dialog',
  styleUrl: './edit-limits-dialog.css',
  templateUrl: './edit-limits-dialog.html',
})
export class EditLimitsDialog implements OnInit {
  sensor = input.required<Sensor>();
  errorMessage = input<string |null>(null)
  save = output<UpdateSensorLimits>();
  cancel = output<void>();


  fb = inject(FormBuilder);

  public changeLimitsForm = this.fb.group({
    limitLl: this.fb.control<number | null>(null),
    limitL: this.fb.control<number | null>(null),
    limitH: this.fb.control<number | null>(null),
    limitHh: this.fb.control<number | null>(null),
  });

  ngOnInit(): void {
    this.changeLimitsForm.patchValue({
      limitLl: this.sensor().limitLl,
      limitL: this.sensor().limitL,
      limitH: this.sensor().limitH,
      limitHh: this.sensor().limitHh,
    });
  }

  onSubmit(){
    this.save.emit(this.changeLimitsForm.getRawValue())
  }


}
