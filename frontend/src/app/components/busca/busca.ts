import { Component, inject, OnInit, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Vitrine } from '../vitrine/vitrine';
import { LocalStorageServices } from '../../services/local-storage-services';
import { GameServices } from '../../services/game/game-services';
import { Game } from '../../models/Game';
import { GameListing } from '../game-listing/game-listing';

@Component({
  imports: [CommonModule, GameListing],
  selector: 'app-busca',
  styleUrl: './busca.css',
  templateUrl: './busca.html',
})
export class Busca implements OnInit {
  private localStrServices = inject(LocalStorageServices);
  private gameServices = inject(GameServices);
  games = signal<Game[]>([]);
  query = signal<string>("");
  
  get notFound() : boolean  {
    return !this.query();
  }

  getQueryFromStorage() {
    this.query.set(this.localStrServices.getItem("query")!);
  }

  ngOnInit(): void {
    this.getQueryFromStorage();
    this.loadFiltered();
  }

  loadFiltered() {
      this.gameServices.getByTitle(this.query()).subscribe({
        next: (data) => {
          this.games.set(this.gameServices.assignList(data));
        },
        error: (error) => console.error(error)
      });
  }
}
