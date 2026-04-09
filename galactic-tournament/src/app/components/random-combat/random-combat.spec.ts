import { ComponentFixture, TestBed } from '@angular/core/testing';

import { RandomCombat } from './random-combat';

describe('RandomCombat', () => {
  let component: RandomCombat;
  let fixture: ComponentFixture<RandomCombat>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [RandomCombat],
    }).compileComponents();

    fixture = TestBed.createComponent(RandomCombat);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
