import { Component, OnDestroy, OnInit, inject } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { Subscription } from 'rxjs';

@Component({
  selector: 'app-cat',
  templateUrl: './cat.component.html',
  styleUrl: './cat.component.css'
})
export class CatComponent implements OnInit, OnDestroy{

  private readonly activatedRoute = inject(ActivatedRoute)

  private sub$!: Subscription

  width = 100

  ngOnDestroy(): void {
    throw new Error('Method not implemented.');
  }
  ngOnInit(): void {

    this.sub$ = this.activatedRoute.queryParams.subscribe(querysParams => { //queryparam all string
      this.width = 100
      if (querysParams['size']) {
        this.width = parseInt(querysParams['size'] as string)
      }
    })
  }

}
