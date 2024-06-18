import { Component, OnInit, WritableSignal, inject, signal } from '@angular/core';
import { SignalService } from '../signal.service';

@Component({
  selector: 'app-bedroom1',
  templateUrl: './bedroom1.component.html',
  styleUrl: './bedroom1.component.css'
})
export class Bedroom1Component implements OnInit{
 

  // question mark is telling not to initialize the variable as will do it later
  // exclaimable mark 
  // counter: WritableSignal<number> = signal(0);

  public readonly service = inject(SignalService);

  ngOnInit(): void {
    
  }


  increase(): void {
    // this.counter++; // no long a number so wont work
    //this.counter.set(this.counter() + 1); // updating the variable throught the function

    // this.counter.update(cnt => cnt + 1); // alt way to set()

    this.service.updateCounter();
  }
}
