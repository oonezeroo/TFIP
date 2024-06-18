import { Component, EventEmitter, Input, Output, input } from '@angular/core';
import { Subject } from 'rxjs';
import { Inventory } from '../models';

@Component({
  selector: 'app-inventory',
  templateUrl: './inventory.component.html',
  styleUrl: './inventory.component.css'
})
export class InventoryComponent {


// @Input({ required: true })
@Input()
inventories: Inventory[] = [];
  

@Output()
onSelection = new Subject<number>();

selected(idx: number) {
  console.log('>>> index: ', idx);
  this.onSelection.next(idx);
}


selectByName(name: string){
  console.info('>>> name: ', name);
}

}
