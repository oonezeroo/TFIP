import { Component, OnDestroy, OnInit, Output, ViewChild } from '@angular/core';
import { Router } from '@angular/router';
import { WebcamComponent, WebcamImage } from 'ngx-webcam';
import { Subject, Subscription } from 'rxjs';
import { UploadService } from '../upload.service';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';

@Component({
  selector: 'app-main',
  templateUrl: './main.component.html',
  styleUrl: './main.component.css'
})
export class MainComponent implements OnInit, OnDestroy{
 

  // TODO: Task 1

  constructor(private readonly router: Router, private readonly service: UploadService, private readonly fb: FormBuilder){
  }

  @ViewChild(WebcamComponent)
  webcam!: WebcamComponent;
  width =  500;
  height = 400
  pics: string[] = []
  sub$!: Subscription
  trigger = new  Subject<void>;
  ratio!: FormGroup;
 

  ngOnInit(): void {
      this.ratio = this.fb.group({
        ratio: this.fb.control('')
      })
      this.submit()
  }

  submit(){
    this.ratio.reset()
  }

  ngOnDestroy(): void {
      this.sub$.unsubscribe();
  }

  @Output()
  onSelection = new Subject<string>()

  ngAfterViewInit(): void {
      this.webcam.trigger = this.trigger;
      this.sub$ = this.webcam.imageCapture.subscribe(
        this.snapshot.bind(this)
      )
  }

  radioClicked(){
    this.height = this.ratio.get('ratio')?.value
  }

  snap(){
    this.trigger.next();
    this.router.navigate(['/image'])
  }

  snapshot(webcamImg: WebcamImage){
    this.service.imageData = webcamImg.imageAsDataUrl;
    this.pics.push(webcamImg.imageAsDataUrl);
  }



}
