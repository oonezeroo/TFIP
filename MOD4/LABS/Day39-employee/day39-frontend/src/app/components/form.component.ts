import { Component, OnDestroy, OnInit, inject } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { Observable, Subscription } from 'rxjs';
import { employees } from '../models';
import { EmployeeServiceService } from '../employee-service.service';
import { Router } from '@angular/router';

@Component({
  selector: 'app-form',
  templateUrl: './form.component.html',
  styleUrl: './form.component.css'
})
export class FormComponent implements OnInit, OnDestroy{
  

  private readonly fb = inject(FormBuilder);
  private readonly service = inject(EmployeeServiceService);
  private readonly router = inject(Router);

  form!: FormGroup;

  employee$!: Subscription;


  ngOnInit(): void {
    this.form = this.fb.group({
      firstname: this.fb.control('', [Validators.required]),
      lastname: this.fb.control('', [Validators.required]),
      email: this.fb.control('', [Validators.required]),
      file: this.fb.control('', [Validators.required]),
      fileSource: this.fb.control('', [Validators.required]),
    })
   
  }

  onFileChange(event: any) {
    if (event.target.files.length > 0) {
      const file = event.target.files[0];
      this.form.patchValue({
        fileSource: file
      });
    }
  }

  submit() {
    const formData = new FormData();
    formData.append('firstname', this.form.get('firstname')?.value);
    formData.append('lastname', this.form.get('lastname')?.value);
    formData.append('email', this.form.get('email')?.value);
    formData.append('file', this.form.get('fileSource')?.value);
    // console.log(this.form.value['fileSource']);
    // console.log(this.form.value)
    this.employee$ = this.service.save(formData).subscribe({
      next: () => {
        this.router.navigate(['/employee-list']);
      }
    });

    
  }

  ngOnDestroy(): void {
    this.employee$.unsubscribe();
  }


}
