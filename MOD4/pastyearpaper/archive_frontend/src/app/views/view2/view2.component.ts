import { Component, OnDestroy, OnInit, inject } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { Subscription } from 'rxjs';
import { ArchiveService } from '../../archive.service';
import { archive } from '../../model';

@Component({
  selector: 'app-view2',
  templateUrl: './view2.component.html',
  styleUrl: './view2.component.css'
})
export class View2Component implements OnInit, OnDestroy{

  private readonly routes = inject(ActivatedRoute)
  private readonly service = inject(ArchiveService)
  sub$!: Subscription
  id: string = ''
  archive: archive[] = []

  ngOnDestroy(): void {
    this.sub$.unsubscribe()
  }
  ngOnInit(): void {
   this.id = this.routes.snapshot.params['id']
   this.sub$ = this.service.getRecord(this.id).subscribe( data => {
    this.archive = data
   })
  }

}
