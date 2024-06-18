import { Component, OnDestroy, OnInit, inject } from '@angular/core';
import { CameraService } from '../../service/camera.service';
import { CameraStore } from '../../service/camera.store';
import { Subscription } from 'rxjs';
import { uploads } from '../../models';

@Component({
  selector: 'app-view',
  templateUrl: './view.component.html',
  styleUrl: './view.component.css'
})
export class ViewComponent implements OnInit, OnDestroy{

  private readonly svc = inject(CameraService);
  private readonly store = inject(CameraStore)
  sub$!: Subscription;
  uploads: uploads[] = []
  
  ngOnInit(): void {
    this.sub$ = this.svc.getAll().subscribe(
      
      (data: uploads[]) => {
        next: this.uploads = data 
              for(let upload of data){
                this.store.saveResult(upload)
              }
              console.log("list saved to storeeeee")
      }
      
    )
  }

  ngOnDestroy(): void {
    this.sub$.unsubscribe()
  }

}
