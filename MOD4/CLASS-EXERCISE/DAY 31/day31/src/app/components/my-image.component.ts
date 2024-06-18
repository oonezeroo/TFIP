import { Component, Input, Output, input } from '@angular/core';
import { Subject } from 'rxjs';

@Component({
  selector: 'app-my-image',
  templateUrl: './my-image.component.html',
  styleUrl: './my-image.component.css'
})
export class MyImageComponent {
// define attribute
// output is how child communicate with parent, vice versa for input
@Input()
imageUrl: string ='/assets/DP.jpeg';

@Input()
caption: string = 'this is input caption';

counter: number = 0

@Output()
onFigureClicked = new Subject<string>()
// we push event into the subject -> app root
// string is the event payload
imageClicked(event: Event) {
  console.info('>>>>> my image component clicked', event);
  this.counter++;
  // fire the event
  this.onFigureClicked.next(this.caption);
  // event is onFigureClicked
}

}
