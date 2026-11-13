import { ComponentFixture, TestBed } from '@angular/core/testing';
import { AcknowledgeDialog } from './acknowledge-dialog';

describe('AcknowledgeDialog', () => {
  let component: AcknowledgeDialog;
  let fixture: ComponentFixture<AcknowledgeDialog>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [AcknowledgeDialog],
    }).compileComponents();

    fixture = TestBed.createComponent(AcknowledgeDialog);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
