import { Component } from '@angular/core';
import { Inventory } from './models';


@Component({
  selector: 'app-root',
  templateUrl: './app.component.html',
  styleUrl: './app.component.css'
})
export class AppComponent {
  title = 'fruits-cart';

 myInventories: Inventory[] = [
   {url: '/assets/apple.png', name: 'apple'},
   {url: '/assets/strawberry.png', name: 'strawberry'},
   {url: '/assets/blueberries.png', name: 'blueberries'},
   {url: '/assets/broccoli.png', name: 'broccoli'}
 ]

 // list of strings selctionsxx
 selections: string[] = [];
 inventorySelected(idx: number){
   console.info('>>> selection: ', this.myInventories[idx]);
   this.selections.push(this.myInventories[idx].name);
 }
 
 removeItem(idx: number) {
   console.log('>>> removing index item: ', idx);
   this.selections.splice(idx, 1);
 }

}
