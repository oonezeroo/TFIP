import { Component, OnDestroy, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { Router } from '@angular/router';

import { UploadService } from '../upload.service';

@Component({
  selector: 'app-picture',
  templateUrl: './picture.component.html',
  styleUrl: './picture.component.css',
})
export class PictureComponent implements OnInit, OnDestroy {
  // TODO: Task 2

  imageData = '';
  form!: FormGroup;
  blob!: Blob;
  isConfirmationShown: any;

  constructor(
    private router: Router,
    private fb: FormBuilder,
    private service: UploadService
  ) {}
  ngOnDestroy(): void {}
  ngOnInit(): void {
    if (!this.service.imageData) {
      this.router.navigate(['/']);
      return;
    }
    this.imageData = this.service.imageData;
    this.form = this.fb.group({
      title: this.fb.control<string>(' ', [
        Validators.required,
        Validators.minLength(5),
      ]),
      comments: this.fb.control<string>(''),
    });
    this.blob = this.dataToImage(this.imageData);

    console.log(this.blob);
  }

  upload() {
    const formData = new FormData();
    formData.append('title', this.form.get('title')?.value);
    formData.append('comments', this.form.get('comments')?.value);
    formData.append('image', this.blob, 'blank1.png');
    let date: Date = new Date();
    formData.append('date', date.getTime().toString());
    this.service.upload(formData).subscribe((result) => {
      this.router.navigate(['/']);
    });
  }

  // TODO: Task 3
  dataToImage(dataURI: String) {
    var byteString = atob(dataURI.split(',')[1]);
    let mimeString = dataURI.split(',')[0].split(';')[0];
    var ab = new ArrayBuffer(byteString.length);
    var ia = new Uint8Array(ab);
    for (var i = 0; i < byteString.length; i++) {
      ia[i] = byteString.charCodeAt(i);
    }
    return new Blob([ab], { type: mimeString });
  }

  confirm() {
    return this.form.dirty;
  }
  
}
