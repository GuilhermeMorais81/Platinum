import { GameSummary } from "./GameSummary";

export class Game {

  id: number;
  title: string;
  price: number;
  salesPercent: number;
  releaseDate: Date;
  description: string;

  constructor(id : number, title: string, price : number, salesPercent : number);

  constructor(
    id: number,
    title: string,
    price: number,
    salesPercent: number,
    releaseDate: Date,
    description: string
  );

  constructor(
    id: number,
    title: string,
    price: number,
    salesPercent: number,
    releaseDate?: Date,
    description?: string
  ) {
    this.id = id;
    this.title = title;
    this.price = price;
    this.salesPercent = salesPercent;
    this.releaseDate = releaseDate ?? new Date();
    this.description = description ?? '';
  }
  
  getTitle() : string {
  return this.title.length! <= 39 ? 
    this.title! :
    this.title.slice(0, 37) + "..."
  }

  getFullTitle() : string {
    return this.title;
  }

  getPrice() : string {
    if(this.salesPercent == 0) 
      return this.price.toFixed(2);
    else 
      return (this.price * (1 - this.salesPercent!)).toFixed(2);
  }

  getPriceNumber() : number {
    if(this.salesPercent == 0) 
      return this.price;
    else 
      return (this.price * (1 - this.salesPercent!));
  }

  getFullPrice() : string {
    return this.price.toFixed(2)!;
  }

  onSale() : boolean {
    return this.salesPercent! > 0;
  }

}