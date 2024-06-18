import { Component } from '@angular/core';
import { Inventory } from './models';

@Component({
  selector: 'app-root',
  templateUrl: './app.component.html',
  styleUrl: './app.component.css'
})
export class AppComponent {
  title = 'fruitcart-wbuttons';


  images: Inventory[] = [
    {url: "/assets/apple.png", name: "apple"},
    {url: "/assets/blueberries.png", name: "blueberries"},
    {url: "/assets/strawberry.png", name: "strawberry"}
  ]

  cart: string[] = []

  addToCart(idx: number){
    this.cart.push(this.images[idx].name)
    console.log(this.cart)
  }

  removeItem(idx: number) {
    console.log(">>> removing item of index ", idx)
    this.cart.splice(idx, 1)
  }

}
