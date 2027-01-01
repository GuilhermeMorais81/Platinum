import { Component, OnInit, output, signal } from '@angular/core';

@Component({
  imports: [],
  selector: 'app-pager',
  styleUrl: './pager.css',
  templateUrl: './pager.html',
})
export class Pager {
  pageNumber = signal<number>(1);
  currentPage = output<number>();

  changePage(steps : number) {
    this.pageNumber.update((x) => x + steps);
    this.currentPage.emit(this.pageNumber());
  }



}
