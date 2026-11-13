import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ProcessSynoptic } from './process-synoptic';

describe('ProcessSynoptic', () => {
  let component: ProcessSynoptic;
  let fixture: ComponentFixture<ProcessSynoptic>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ProcessSynoptic],
    }).compileComponents();

    fixture = TestBed.createComponent(ProcessSynoptic);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
