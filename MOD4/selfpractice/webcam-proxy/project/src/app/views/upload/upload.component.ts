import { Component, OnDestroy, OnInit } from '@angular/core';
import { FormBuilder, FormGroup } from '@angular/forms';
import { Router } from '@angular/router';
import { CameraService } from '../../camera.service';
import { CameraStore } from '../../camera.store';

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


// IN BE, List<MultipartFile>

// imageData = "";
//   form!: FormGroup;
//   blob!: Blob;
//   selectedFiles: File[] = []; // Array to hold the selected files

//   constructor(
//     private router: Router, 
//     private fb: FormBuilder,
//     private cameraSvc: CameraService
//   ) {}

//   ngOnDestroy(): void {}

//   ngOnInit(): void {
//     if (!this.cameraSvc.imageData) {
//       this.router.navigate(['/']);
//       return;
//     }
//     this.imageData = this.cameraSvc.imageData;
//     this.form = this.fb.group({
//       name: this.fb.control<string>(''),
//       comments: this.fb.control<string>(''),
//       files: this.fb.control<File[]>([]) // Add a control for files
//     });
//     this.blob = this.dataURItoBlob(this.imageData);
//     console.log(this.blob);
//   }

//   onFileSelected(event: any) {
//     if (event.target.files) {
//       this.selectedFiles = Array.from(event.target.files); // Convert FileList to array
//       this.form.patchValue({ files: this.selectedFiles });

//       // Optionally, you can handle file preview for the first selected image
//       const reader = new FileReader();
//       reader.onload = (e: any) => {
//         this.imageData = e.target.result;
//       };
//       reader.readAsDataURL(this.selectedFiles[0]);
//     }
//   }

//   upload() {
//     const formData = new FormData();
//     formData.append("name", this.form.get('name')?.value);
//     formData.append("comments", this.form.get('comments')?.value);
//     formData.append("image", this.blob, 'blank1.jpeg');
    
//     // Append the selected files to the FormData
//     this.selectedFiles.forEach((file, index) => {
//       formData.append(`files[]`, file, file.name);
//     });

//     this.cameraSvc.upload(formData).subscribe((result) => {
//       this.router.navigate(['/']);
//     });
//   }

//   dataURItoBlob(dataURI: string): Blob {
//     const byteString = atob(dataURI.split(',')[1]);
//     const mimeString = dataURI.split(',')[0].split(':')[1].split(';')[0];
//     const ab = new ArrayBuffer(byteString.length);
//     const ia = new Uint8Array(ab);
//     for (let i = 0; i < byteString.length; i++) {
//       ia[i] = byteString.charCodeAt(i);
//     }
//     return new Blob([ab], { type: mimeString });
//   }