import { Component, inject, Input, OnInit, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Game } from "../../models/Game";
import { Router, RouterLink } from '@angular/router';
import { CestaService } from '../../services/cesta/cesta-service';
import { GameServices } from '../../services/game/game-services';
import { API_URL } from '../../../api.constants';

@Component({
  imports: [CommonModule, RouterLink],
  selector: 'app-vitrine',
  styleUrl: './vitrine.css',
  templateUrl: './vitrine.html',
})
export class Vitrine implements OnInit {
  private cestaService = inject(CestaService);
  private gameServices = inject(GameServices);

  API = API_URL;
  lista = signal<Game[]>([]);

  ngOnInit(): void {
    this.gameServices.getAll().subscribe({
      next: (data) => {
        for(let game of data)
          this.lista().push(
            new Game(
              game.id, 
              game.title, 
              game.price, 
              game.salesPercent
            )
        );
      },
      error: (error) => {
        console.error(error);
      }
    });
  }

  addToCesta(game : Game) {
    this.cestaService.addToCesta(game);
  }
}
