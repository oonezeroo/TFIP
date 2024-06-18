import { Component, OnDestroy, OnInit } from '@angular/core';
import { FormBuilder, FormGroup } from '@angular/forms';
import { Router } from '@angular/router';
import { CameraService } from '../../service/camera.service';

@Component({
  selector: 'app-upload',
  templateUrl: './upload.component.html',
  styleUrl: './upload.component.css'
})
export class UploadComponent implements OnInit, OnDestroy{

  imageData = ""
  form!: FormGroup;
  blob!: Blob;

  constructor(private router: Router, private fb: FormBuilder,
      private cameraSvc : CameraService){

  }
  ngOnDestroy(): void {
   
  }
  ngOnInit(): void {
      if(!this.cameraSvc.imageData){
        this.router.navigate(['/'])
        return;
      }
      this.imageData = this.cameraSvc.imageData;
      this.form = this.fb.group(
        {
          name: this.fb.control<string>(''),
          comments: this.fb.control<string>(''),
        }
      );
      this.blob = this.dataURItoBlob(this.imageData);
      console.log(this.blob);
  }

  upload(){
    const formData = new FormData()
    formData.append("name", this.form.get('name')?.value)
    formData.append("comments", this.form.get('comments')?.value)
    formData.append("image", this.blob, 'blank1.jpeg')
    this.cameraSvc.upload(formData).subscribe((result)=>{
      this.router.navigate(['/']);
    })
  }

  dataURItoBlob(dataURI: String){
    var byteString = atob(dataURI.split(',')[1]);
    let mimeString = dataURI.split(',')[0].split(';')[0];
    var ab = new ArrayBuffer(byteString.length)
    var ia = new Uint8Array(ab)
    for(var i =0; i <byteString.length; i++){
      ia[i] = byteString.charCodeAt(i);
    }
    return new Blob([ab], {type: mimeString});
  }


}
