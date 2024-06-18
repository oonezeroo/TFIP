import { Component, Input, Output } from '@angular/core';
import { Subject } from 'rxjs';

@Component({
  selector: 'app-cart',
  templateUrl: './cart.component.html',
  styleUrl: './cart.component.css'
})
export class CartComponent {

  @Input()
  myCart: string[] = [];

  @Output()
  onRemove = new Subject<number>();

  remove(idx: number){
    console.log('>>> removing item ', idx )
    this.onRemove.next(idx)
  }

}
