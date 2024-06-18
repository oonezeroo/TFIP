import { Component, OnDestroy, OnInit, inject } from '@angular/core';
import { Title } from '@angular/platform-browser';
import { ActivatedRoute, Router } from '@angular/router';
import { Subscription } from 'rxjs';

@Component({
  selector: 'app-cat',
  templateUrl: './cat.component.html',
  styleUrl: './cat.component.css'
})
export class CatComponent implements OnInit, OnDestroy {

  private readonly router = inject(Router)
  private readonly activatedRoute = inject(ActivatedRoute)
  private readonly title = inject(Title)

  private sub$!: Subscription

  width = 100

  ngOnInit(): void {
    this.title.setTitle('Cat')
    this.sub$ = this.activatedRoute.queryParams.subscribe(
      (queryParams: any) => {
        console.info('>>> queryParams: ', queryParams)
        this.width = 100
        if (!!queryParams['size'])
          this.width = parseInt(queryParams['size'])
      }
    )
  }
  ngOnDestroy(): void {

  }

}
