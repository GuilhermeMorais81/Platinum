import { Component, inject, OnInit, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Vitrine } from '../vitrine/vitrine';
import { LocalStorageServices } from '../../services/local-storage-services';

@Component({
  imports: [CommonModule, Vitrine],
  selector: 'app-busca',
  styleUrl: './busca.css',
  templateUrl: './busca.html',
})
export class Busca implements OnInit {
  private localStrServices = inject(LocalStorageServices);
  query = signal<string>("");
  
  get notFound() : boolean  {
    return !this.query();
  }

  getQueryFromStorage() {
    this.query.set(this.localStrServices.getItem("query")!);
  }

  ngOnInit(): void {
    this.getQueryFromStorage();
  }
}
