import { ComponentFixture, TestBed } from '@angular/core/testing';
import { EditLimitsDialog } from './edit-limits-dialog';

describe('EditLimitsDialog', () => {
  let component: EditLimitsDialog;
  let fixture: ComponentFixture<EditLimitsDialog>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [EditLimitsDialog],
    }).compileComponents();

    fixture = TestBed.createComponent(EditLimitsDialog);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
