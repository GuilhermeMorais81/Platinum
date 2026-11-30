import { Component, OnInit, inject, signal } from '@angular/core';
import { CestaModel } from '../../models/CestaModel';
import { CommonModule } from '@angular/common';
import { ItemCesta } from '../../models/ItemCesta';
import { CestaService } from '../../services/cesta/cesta-service';
import { UIMessage } from '../ui-message/ui-message';
import { LocalStorageServices } from '../../services/local-storage-services';
import { PedidoServices } from '../../services/pedido/pedido-services';
import { MessageServices } from '../../services/message-services';
import { PedidoRes } from '../../DTOs/PedidoRes';
import { ClienteServices } from '../../services/cliente/cliente-services';
import { Router } from '@angular/router';

@Component({
  imports: [CommonModule, UIMessage],
  selector: 'app-cesta',
  styleUrl: './cesta.css',
  templateUrl: './cesta.html',
})
export class Cesta implements OnInit {
  private router = inject(Router);
  private cestaService = inject(CestaService);
  private localStrService = inject(LocalStorageServices);
  private pedidoService = inject(PedidoServices);
  private messageService = inject(MessageServices);
  private clienteServices = inject(ClienteServices);
  cesta = signal<CestaModel>(new CestaModel());

  ngOnInit(): void {
    this.cesta.set(this.cestaService.getCesta());
  }

  doPedido() : void {
    if(this.clienteServices.isUserLogged()) {
      this.pedidoService.save(this.cesta()).subscribe({
        next: (data) => {
          this.emptyCesta();
          this.messageService.throwMessage(`Seu pedido foi salvo com sucesso. Numero: ${data.id}`, "success");
        },
        error: (error) => {
          this.messageService.throwMessage(error.error, "danger");
        }
      })
    }
    else this.router.navigate(["/login"]);
  }

  isEmpty() : boolean {
    return this.cesta().itens.length === 0;
  }

  getTotalValue(): string {
    let sum : number = 0;
    for(let item of this.cesta().itens) 
      sum = sum + item.total;
    return sum.toFixed(2);
  }

  getPrice(item : ItemCesta) : string {
    if(item.game?.salesPercent == 0) 
      return item.game?.price.toFixed(2);
    else 
      return (item.game?.price! * (1 - item.game?.salesPercent!)).toFixed(2);
  }

  emptyCesta() {
    this.localStrService.removeItem("cesta");
    this.cesta.set(new CestaModel());
  }

  cleanCesta() {
    this.localStrService.removeItem("cesta");
    window.location.reload();
  }

  
}
