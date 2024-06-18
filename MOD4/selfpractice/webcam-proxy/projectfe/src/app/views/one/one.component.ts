import { Component, OnDestroy, OnInit, inject } from '@angular/core';
import { CameraStore } from '../../service/camera.store';
import { ActivatedRoute } from '@angular/router';
import { CameraService } from '../../service/camera.service';
import { Subscription } from 'rxjs';
import { uploads } from '../../models';

@Component({
  selector: 'app-one',
  templateUrl: './one.component.html',
  styleUrl: './one.component.css'
})
export class OneComponent implements OnInit, OnDestroy{

  constructor( private readonly store: CameraStore, private readonly routes: ActivatedRoute){}
  private readonly service = inject(CameraService)

  sub$!: Subscription;
  results$!: uploads | undefined;
  id: string = ''
  
  
  ngOnInit(): void {
  this.id = this.routes.snapshot.params['id']
  console.log("id isss " + this.id)
    if(this.results$){
      console.log("Load b4, can load from store again")
      this.sub$ = this.store.getUploadById(this.id).subscribe(
         (data: uploads | undefined) =>{ this.results$ = data}
      )
    }else {
      console.log("store got nothing, calling from service")
      this.sub$ = this.service.getOne("a").subscribe(
        data => this.results$ = data,
        error => console.error(error)
      )
    }
  }

  ngOnDestroy(): void {
    this.sub$.unsubscribe()
  }

}
