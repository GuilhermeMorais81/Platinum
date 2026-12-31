import { inject, Inject, Injectable } from '@angular/core';
import { GameSummary } from '../../models/GameSummary';
import { Observable } from 'rxjs';
import { HttpClient } from '@angular/common/http';
import { API_URL } from '../../../api.constants';
import { Game } from '../../models/Game';
import { Console } from 'console';

@Injectable({
    providedIn: 'root'
})
export class GameServices {
    private http = inject(HttpClient);

    getAll(page : number, pageSize : number) : Observable<GameSummary[]> {
        return this.http.get<GameSummary[]>(`${API_URL}/games`, {
            params: {
                page: page,
                pageSize: pageSize
            }
        });
    }

    getOne(id : number) : Observable<Game> {
        return this.http.get<Game>(`${API_URL}/games/${id}`);
    }

    getByTitle(title : string) : Observable<GameSummary[]> {
        return this.http.get<GameSummary[]>(`${API_URL}/games/search=${title}`);
    }

    public assignList(data : GameSummary[]) : Game[] {
        return data.map(game => 
            new Game(
                game.id, 
                game.title, 
                game.price, 
                game.salesPercent
            )
        );
  }
}
