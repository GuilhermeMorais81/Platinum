import { Component, Input, OnInit, inject, input, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Game } from '../../models/Game';
import { DatePipe } from '@angular/common';
import { CestaService } from '../../services/cesta/cesta-service';
import { GameServices } from '../../services/game/game-services';
import { API_URL } from '../../../api.constants';
import { FormsModule } from '@angular/forms';

@Component({
  imports: [CommonModule, DatePipe, FormsModule],
  selector: 'app-detalhe',
  styleUrl: './detalhe.css',
  templateUrl: './detalhe.html',
})
export class Detalhe implements OnInit {
  @Input() id! : string;
  private cestaService = inject(CestaService);
  private gameServices = inject(GameServices);
  game= signal<Game | null>(null);
  API = API_URL;
  quantity = 1;
  
  get notFound() : boolean {
    return this.game === null;
  }

  ngOnInit(): void {
    this.gameServices.getOne(Number(this.id)).subscribe({
      next: (data) => {
        this.game.set(new Game(
          data.id, 
          data.title, 
          data.price, 
          data.salesPercent, 
          new Date(data.releaseDate), 
          data.description,
          data.stock
        ));
      },
      error: (error) => {
        console.error(error);
      }
    })
  }

  addToCesta(game : Game) {
    this.cestaService.addToCesta(game, this.quantity);
  }
}
