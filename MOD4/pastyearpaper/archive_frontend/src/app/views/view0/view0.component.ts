import { Component, OnDestroy, OnInit, inject } from '@angular/core';
import { archive } from '../../model';
import { Subscription } from 'rxjs';
import { Router } from '@angular/router';
import { ArchiveService } from '../../archive.service';

@Component({
  selector: 'app-view0',
  templateUrl: './view0.component.html',
  styleUrl: './view0.component.css'
})
export class View0Component implements OnInit, OnDestroy{

  private readonly router = inject(Router)
  private readonly service = inject(ArchiveService)

  sub$!: Subscription

  archive: archive[] = []

  ngOnInit(): void {
    this.sub$ = this.service.getAll().subscribe({ 
     next: data => {
      this.archive = data
     },
     error: err => console.error('Failed to load employee list', err)
    })
  }

  view(id: string){
    console.log(id)
    this.router.navigate(['/archive/', id])
  }
  ngOnDestroy(): void {
    this.sub$.unsubscribe()
  }

}
