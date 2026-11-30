import { inject, Injectable, Service } from '@angular/core';
import { Pedido } from '../../DTOs/Pedido';
import { CestaModel } from '../../models/CestaModel';
import { ClienteServices } from '../cliente/cliente-services';
import { ItemCesta } from '../../models/ItemCesta';
import { ItemPedido } from '../../DTOs/ItemPedido';
import { Observable } from 'rxjs';
import { HttpClient } from '@angular/common/http';
import { API_URL } from '../../../api.constants';
import { PedidoRes } from '../../DTOs/PedidoRes';

@Injectable({
    providedIn: 'root'
})
export class PedidoServices {
    private clienteServices = inject(ClienteServices);
    private http = inject(HttpClient);

    save(cesta : CestaModel) : Observable<PedidoRes> {
        return this.http.post<PedidoRes>(`${API_URL}/pedidos`, this.buildPedido(cesta));
    }

    buildPedido(cesta : CestaModel): Pedido {
        return {
            clienteId: this.clienteServices.getId(),
            itens: cesta.itens.map((item) => this.buildItemPedido(item))
        }
    } 

    buildItemPedido(itemCesta : ItemCesta) : ItemPedido {
        return {
            gameId: itemCesta.game?.id ?? 0,
            quantity: itemCesta.quantity
        }
    }
}
