import { AfterViewInit, Component, OnDestroy, OnInit, ViewChild } from '@angular/core';
import { WebcamComponent, WebcamImage } from 'ngx-webcam';
import { Subject, Subscription } from 'rxjs';
import { CameraService } from '../../service/camera.service';
import { Router } from '@angular/router';

@Component({
  selector: 'app-camera',
  templateUrl: './camera.component.html',
  styleUrl: './camera.component.css'
})
export class CameraComponent implements OnInit, OnDestroy, AfterViewInit{

  constructor(private router: Router, private cameraSvc: CameraService){
  }

  @ViewChild(WebcamComponent)
  webcam!: WebcamComponent;
  width =  400;
  height = 400
  pics: string[] = []
  sub$!: Subscription
  trigger = new  Subject<void>;
 

  ngOnInit(): void {
      console.log("init ... " + this.webcam);
  }

  ngOnDestroy(): void {
      this.sub$.unsubscribe();
  }

  ngAfterViewInit(): void {
      this.webcam.trigger = this.trigger;
      this.sub$ = this.webcam.imageCapture.subscribe(
        this.snapshot.bind(this)
      )
  }

  snap(){
    this.trigger.next();
  }

  snapshot(webcamImg: WebcamImage){
    this.cameraSvc.imageData = webcamImg.imageAsDataUrl;
    this.pics.push(webcamImg.imageAsDataUrl);
  }
}
