import { Component, OnDestroy, OnInit, inject } from '@angular/core';
import { Title } from '@angular/platform-browser';
import { ActivatedRoute, Router } from '@angular/router';
import { Subscription } from 'rxjs';

@Component({
  selector: 'app-dog',
  templateUrl: './dog.component.html',
  styleUrl: './dog.component.css'
})
export class DogComponent implements OnInit, OnDestroy {
  

  private readonly activatedRoute = inject(ActivatedRoute)
  private readonly router = inject(Router)
  private readonly title = inject(Title)

  dogImg = ''
  breed = ''
  sub$!: Subscription

  ngOnInit(): void {
    console.info('entering component, oninit')
    
    this.activatedRoute.params.subscribe(params => {
      console.log(">>>> params name: ", params)
      const b = params['breed']
      this.activatedRoute.snapshot.params['breed']
      this.dogImg = `assets/${this.breed}.jpg`
    })
    
  }

  back(){
    this.router.navigate(['/'])

  }


  ngOnDestroy(): void {
    console.log('leaving component, ondestroy')
    this.sub$.unsubscribe()


  }

}
