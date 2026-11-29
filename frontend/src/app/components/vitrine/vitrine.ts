import { Component, inject, Input, model, OnInit, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Game } from "../../models/Game";
import { Router, RouterLink } from '@angular/router';
import { CestaService } from '../../services/cesta/cesta-service';
import { GameServices } from '../../services/game/game-services';
import { API_URL } from '../../../api.constants';
import { GameSummary } from '../../models/GameSummary';

@Component({
  imports: [CommonModule, RouterLink],
  selector: 'app-vitrine',
  styleUrl: './vitrine.css',
  templateUrl: './vitrine.html',
})
export class Vitrine implements OnInit {
  private cestaService = inject(CestaService);
  private gameServices = inject(GameServices);

  query = model<string>('');

  API = API_URL;
  lista = signal<Game[]>([]);

  ngOnInit(): void {
    !this.query() ? this.loadAll() : this.loadFiltered();
    console.log(this.query());
    console.log(this.lista())
  }

  loadAll() {
    this.gameServices.getAll().subscribe({
      next: (data) => {
        console.log(data);
        this.assignList(data);
      },
      error: (error) => console.error(error)
    });
  }

  loadFiltered() {
    this.gameServices.getByTitle(this.query()).subscribe({
      next: (data) => {
        console.log(data);
        this.assignList(data);
      },
      error: (error) => console.error(error)
    });
  }

  assignList(data : GameSummary[]) : void {
    const games : Game[] = data.map(game => 
      new Game(
        game.id, 
        game.title, 
        game.price, 
        game.salesPercent
      )
    );
    console.log(games);
    this.lista.set(games);
  }

  addToCesta(game : Game) {
    this.cestaService.addToCesta(game);
  }
}
