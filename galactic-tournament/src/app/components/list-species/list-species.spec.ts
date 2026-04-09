import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ListSpecies } from './list-species';

describe('ListSpecies', () => {
  let component: ListSpecies;
  let fixture: ComponentFixture<ListSpecies>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ListSpecies],
    }).compileComponents();

    fixture = TestBed.createComponent(ListSpecies);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
