import { Component, OnInit, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Game } from '../../models/Game';
import { DatePipe } from '@angular/common';
import { CestaService } from '../../services/cesta/cesta-service';

@Component({
  imports: [CommonModule, DatePipe],
  selector: 'app-detalhe',
  styleUrl: './detalhe.css',
  templateUrl: './detalhe.html',
})
export class Detalhe implements OnInit {
  private cestaService = inject(CestaService);
  game : Game | null = null;
  
  get notFound() : boolean {
    return this.game === null;
  }

  ngOnInit(): void {
    let json : string | null = localStorage.getItem("gameDetail");
    if(json !== null) this.game = JSON.parse(json);
  }

  addToCesta(game : Game) {
    this.cestaService.addToCesta(game);
  }

  getTitle() : string {
    return this.game?.title.length! <= 39 ? 
      this.game?.title! :
      this.game?.title.slice(0, 37) + "..."
  }

    getFullTitle() : string {
      return this.game?.title!;
    }

    getPrice() : string {
      if(this.game?.salesPercent == 0) 
          return this.game?.price.toFixed(2);
      else 
          return (this.game?.price! * (1 - this.game?.salesPercent!)).toFixed(2);
    }

    getPriceNumber() : number {
      if(this.game?.salesPercent == 0) 
        return this.game.price;
      else 
        return (this.game?.price! * (1 - this.game?.salesPercent!));
    }

    getFullPrice() : string {
      return this.game?.price.toFixed(2)!;
    }

    onSale() : boolean {
      return this.game?.salesPercent! > 0;
    }
}
