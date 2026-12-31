import { Component, model } from '@angular/core';
import { RouterLink } from '@angular/router';
import { API_URL } from '../../../api.constants';
import { Game } from '../../models/Game';

@Component({
  imports: [RouterLink],
  selector: 'app-game-listing',
  styleUrl: './game-listing.css',
  templateUrl: './game-listing.html',
})
export class GameListing {
  games = model.required<Game[]>();
  emptyMessage = model.required<string>();
  API = API_URL;
}
