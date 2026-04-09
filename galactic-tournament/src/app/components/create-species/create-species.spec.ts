import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CreateSpecies } from './create-species';

describe('CreateSpecies', () => {
  let component: CreateSpecies;
  let fixture: ComponentFixture<CreateSpecies>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [CreateSpecies],
    }).compileComponents();

    fixture = TestBed.createComponent(CreateSpecies);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
