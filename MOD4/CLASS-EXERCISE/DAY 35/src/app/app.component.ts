import { Component, OnInit, inject } from '@angular/core';
import { Router } from '@angular/router';
import { PolarBearService } from './polarbear.service';
import { Title } from '@angular/platform-browser';

@Component({
  selector: 'app-root',
  templateUrl: './app.component.html',
  styleUrl: './app.component.css'
})
export class AppComponent implements OnInit{
  ngOnInit(): void {
    this.title.setTitle('main')
  }

  private readonly router = inject(Router)
  private readonly polarSvc = inject(PolarBearService)
  private readonly title = inject(Title)

  dogBreeds:string[] = ['mastif', 'labrador'];


  polarBear(){
    this.polarSvc.image = 'assets/polarbear.jpeg'
    this.router.navigate(['/polarbear'])
  }
  bigCat(){
    this.router.navigate(['/cat'], {queryParams: {breed: 'cat'}})
  }
}
