import { Component, signal, inject, OnInit } from '@angular/core';
import { RouterOutlet, RouterLinkWithHref } from '@angular/router';
import { LucideUser } from '@lucide/angular';
import { Router } from '@angular/router';
import { ClienteServices } from './services/cliente/cliente-services';

@Component({
  selector: 'app-root',
  imports: [RouterOutlet, LucideUser],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App {
  private router = inject(Router);
  private clienteServices = inject(ClienteServices);
  protected readonly title = signal('Platinum');
  query : string = "";
  
  catchQuery(event : Event) : void {
    const raw = event.target as HTMLInputElement;
    this.query = raw.value;
  }

  sendQuery() : void {
    localStorage.setItem("query", JSON.stringify(this.query));
    this.router.url === "/busca" ? 
      window.location.reload() : 
      this.router.navigate(["/busca"]);
  }
}
