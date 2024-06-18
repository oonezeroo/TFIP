import { Injectable, Signal, WritableSignal, signal } from '@angular/core';

@Injectable({
  providedIn: 'root'
})
export class SignalService {

  public counterSignal: WritableSignal<number> = signal(0); // if direct access this varable, anyone can write

  public readonly counter: Signal<number> = this.counterSignal.asReadonly(); // any component can use it to read data // be clear 1 component read reads only, while another update updates only

  constructor() { }

  public updateCounter(){
    this.counterSignal.update(cntSignal => cntSignal + 1);
  }

  
}
