import { Component, inject, Input, model, OnInit, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Game } from "../../models/Game";
import { Router, RouterLink } from '@angular/router';
import { CestaService } from '../../services/cesta/cesta-service';
import { GameServices } from '../../services/game/game-services';
import { API_URL } from '../../../api.constants';
import { GameSummary } from '../../models/GameSummary';
import { GameListing } from '../game-listing/game-listing';

@Component({
  imports: [CommonModule, GameListing],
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
    this.loadAll();
    console.log(this.lista().length);
  }

  loadAll() {
    this.gameServices.getAll(0, 20).subscribe({
      next: (data) => {
        this.lista.set(this.gameServices.assignList(data));
      },
      error: (error) => console.error(error)
    });
  }
}
