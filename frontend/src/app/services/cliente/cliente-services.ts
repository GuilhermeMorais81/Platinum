import { HttpClient } from '@angular/common/http';
import { inject, Injectable, signal } from '@angular/core';
import { Observable } from 'rxjs';
import { API_URL } from '../../../api.constants';
import { Cliente } from '../../models/Cliente';
import { LoginReq } from '../../DTOs/LoginReq';
import { LocalStorageServices } from '../local-storage-services';
import { LoginRes } from '../../DTOs/LoginRes';
import { changePasswdReq } from '../../DTOs/changePasswdReq';
import { PasswdRecovery } from '../../DTOs/PasswdRecovery';

@Injectable({
    providedIn: 'root'
})
export class ClienteServices {
    private localStrServices = inject(LocalStorageServices);
    private http = inject(HttpClient);
    isUserLogged = signal<boolean>(this.localStrServices.getItem("cliente") !== null)

    signUp(cliente : Cliente) : Observable<unknown> {
        if(!this.isUserLogged())
            throw new Error("Usuario não está logado");
        return this.http.post(`${API_URL}/clientes`, cliente);
    }

    login(loginReq : LoginReq): Observable<unknown> {
        return this.http.post(`${API_URL}/clientes/login`, loginReq);
    }

    updatePassword(changePasswd : changePasswdReq) : Observable<unknown> {
        if(!this.isUserLogged())
            throw new Error("Usuario não está logado");
        return this.http.post(`${API_URL}/clientes/change-passwd`, changePasswd);
    }

    sendPasswordRecovery(passwdRecovery : PasswdRecovery) {
        return this.http.post(`${API_URL}/password-recovery`, passwdRecovery);
    }

    logOut() : void {
        this.localStrServices.removeItem("cliente");
        window.location.reload();
    }

    getName() : string {
        if(!this.isUserLogged()) {
            console.error("usuario não está logado");
            return "";
        }
        return this.localStrServices.getItem<LoginRes>("cliente")?.name!;
    }

    getId() : number {
        if(!this.isUserLogged()) {
            console.error("usuario não está logado");
            return 0;
        }
        return this.localStrServices.getItem<LoginRes>("cliente")?.id!;
    }
}
