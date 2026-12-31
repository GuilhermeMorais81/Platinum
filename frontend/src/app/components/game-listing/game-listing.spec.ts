import { ComponentFixture, TestBed } from '@angular/core/testing';
import { GameListing } from './game-listing';

describe('GameListing', () => {
  let component: GameListing;
  let fixture: ComponentFixture<GameListing>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [GameListing],
    }).compileComponents();

    fixture = TestBed.createComponent(GameListing);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
