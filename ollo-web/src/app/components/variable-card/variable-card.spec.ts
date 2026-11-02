import { ComponentFixture, TestBed } from '@angular/core/testing';
import { VariableCard } from './variable-card';

describe('VariableCard', () => {
  let component: VariableCard;
  let fixture: ComponentFixture<VariableCard>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [VariableCard],
    }).compileComponents();

    fixture = TestBed.createComponent(VariableCard);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
