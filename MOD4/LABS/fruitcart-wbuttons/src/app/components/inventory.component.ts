import { Component, Input, Output } from '@angular/core';
import { Inventory } from '../models';
import { Subject } from 'rxjs';

@Component({
  selector: 'app-inventory',
  templateUrl: './inventory.component.html',
  styleUrl: './inventory.component.css'
})
export class InventoryComponent {
  @Input()
  Inventories: Inventory[] = [];

  @Output()
  onSelection = new Subject<number>();

  select(idx: number){
    this.onSelection.next(idx);
  }



}
