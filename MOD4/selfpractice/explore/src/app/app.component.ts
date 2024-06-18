import { AfterViewInit, Component, ViewChild } from '@angular/core';
import { SubComponent } from './components/sub.component';

@Component({
  selector: 'app-root',
  templateUrl: './app.component.html',
  styleUrl: './app.component.css'
})
export class AppComponent implements AfterViewInit{
  
  title = 'explore';

  input:string = " this is input from parent";


  name: string = ''

  outputAction(nameCollected: string){
    localStorage.setItem('login', JSON.stringify(this.name = nameCollected))
    console.log("saved to localStorage!")
  }


  goBack(){
    console.log("going back...")
  }


  @ViewChild('regForm') regForm!: SubComponent;

  ngAfterViewInit(): void {
    if (this.regForm) {
      this.regForm.viewChild();
    }
  }

  viewChild() {
    console.log("viewing child in parent component");
    if (this.regForm) {
      this.regForm.viewChild();
    }
  }

 
}
