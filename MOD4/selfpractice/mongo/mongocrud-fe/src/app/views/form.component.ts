import { Component, OnDestroy, OnInit, inject } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { EmployeeService } from '../employee.service';
import { employee } from '../models';
import { Router } from '@angular/router';
import { Subscription } from 'rxjs';

@Component({
  selector: 'app-form',
  templateUrl: './form.component.html',
  styleUrl: './form.component.css'
})
export class FormComponent implements OnInit, OnDestroy{
 
  
  private readonly fb = inject(FormBuilder)
  private readonly service = inject(EmployeeService)
  private readonly router = inject(Router)
  
 
  form!: FormGroup;
  employee$!: Subscription;
  
  ngOnInit(): void {
    this.createForm()
   
  }

  createForm(){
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

  submit(){
    const formData = new FormData();
    formData.append('firstname', this.form.get('firstname')?.value);
    formData.append('lastname', this.form.get('lastname')?.value);
    formData.append('email', this.form.get('email')?.value);
    formData.append('file', this.form.get('fileSource')?.value);

    this.employee$ = this.service.saveEmployee(formData).subscribe({
      next: (response) => {
        console.log('Submit function called');
        console.log('Response body:', response); 
        this.router.navigate(['/employeelist'])
      },
      error: (error) => {
        console.error('Error saving employee:', error);
        
      }
    })
  }

  ngOnDestroy(): void {
    this.employee$.unsubscribe()
  }

}
