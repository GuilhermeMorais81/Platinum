import { inject, Inject, Injectable } from '@angular/core';
import { GameSummary } from '../../models/GameSummary';
import { Observable } from 'rxjs';
import { HttpClient } from '@angular/common/http';
import { API_URL } from '../../../api.constants';

@Injectable({
    providedIn: 'root'
})
export class GameServices {
    private http = inject(HttpClient);

    getAll() : Observable<GameSummary[]> {
        return this.http.get<GameSummary[]>(`${API_URL}/games`);
    }
}
