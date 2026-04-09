import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ManualCombat } from './manual-combat';

describe('ManualCombat', () => {
  let component: ManualCombat;
  let fixture: ComponentFixture<ManualCombat>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ManualCombat],
    }).compileComponents();

    fixture = TestBed.createComponent(ManualCombat);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
