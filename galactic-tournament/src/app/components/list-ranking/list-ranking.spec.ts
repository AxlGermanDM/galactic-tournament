import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ListRanking } from './list-ranking';

describe('ListRanking', () => {
  let component: ListRanking;
  let fixture: ComponentFixture<ListRanking>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ListRanking],
    }).compileComponents();

    fixture = TestBed.createComponent(ListRanking);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
