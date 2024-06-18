import { HttpClient } from '@angular/common/http';
import { Component, OnInit, inject } from '@angular/core';
import { FormBuilder, FormControl, FormGroup, Validators } from '@angular/forms';

@Component({
  selector: 'app-file-upload',
  templateUrl: './file-upload.component.html',
  styleUrl: './file-upload.component.css'
})
export class FileUploadComponent implements OnInit{


  private readonly fb = inject(FormBuilder);
  private readonly http = inject(HttpClient);

  form = new FormGroup({
    file: new FormControl('', [Validators.required]),
    fileSource: new FormControl('', [Validators.required])
  });


  get f() {
    return this.form.controls;
  }

  onFileSelected(event: any) {
    if (event.target.files.length > 0) {
      const file = event.target.files[0];
      this.form.patchValue({ // detect changes when add a new file
        fileSource: file
      })
    }
  }


  submit() {
    const formData = new FormData();
    const fileSourceValue = this.form.get('fileSource')?.value;

    if (fileSourceValue !== null && fileSourceValue !== undefined) {
      formData.append('file', fileSourceValue);
    }

    this.http.post('http://localhost:8080/file-upload', formData).subscribe(response => {
      console.log(response);
      alert("File uploaded successfully");
    }  )
  }


  ngOnInit(): void {
    
  }
}
