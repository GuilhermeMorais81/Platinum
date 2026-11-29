import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { API_URL } from '../../../api.constants';
import { Cliente } from '../../models/Cliente';
import { LoginReq } from '../../DTOs/loginReq';
import { LoginRes } from '../../DTOs/LoginRes';

@Injectable({
    providedIn: 'root'
})
export class ClienteServices {
    private http = inject(HttpClient);

    signUp(cliente : Cliente) : Observable<unknown> {
        return this.http.post(`${API_URL}/clientes`, cliente);
    }

    login(loginReq : LoginReq): Observable<unknown> {
        return this.http.post(`${API_URL}/clientes/login`, loginReq);
    }

    storeInfo(cliente : unknown) : void {
        if(cliente)
            localStorage.setItem("cliente", JSON.stringify(cliente));
    }
}
