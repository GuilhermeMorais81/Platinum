import { ItemPedido } from "./ItemPedido";

export interface Pedido {
    clienteId : number;
    itens : ItemPedido[];
}