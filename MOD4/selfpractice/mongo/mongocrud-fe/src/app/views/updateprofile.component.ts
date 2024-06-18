import { Component, OnInit, inject } from '@angular/core';
import { FormBuilder, FormGroup } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { EmployeeService } from '../employee.service';
import { employee } from '../models';
import { Subscription } from 'rxjs';

@Component({
  selector: 'app-updateprofile',
  templateUrl: './updateprofile.component.html',
  styleUrl: './updateprofile.component.css'
})
export class UpdateprofileComponent implements OnInit{
  private readonly fb = inject(FormBuilder)
  private readonly routes = inject(ActivatedRoute)
  private readonly router = inject(Router)
  private readonly service = inject(EmployeeService)

  editForm!: FormGroup
  id: string = ''
  employee$!: Subscription
  employee!: employee

  ngOnInit(): void {
    this.id = this.routes.snapshot.params['id'];

    this.loadForm()

    this.employee$ = this.service.getEmployeeById(this.id).subscribe(data => {
      this.employee = data[0]
      console.log("got fr be", this.employee.firstname)
      this.editForm.controls["firstname"].setValue(this.employee.firstname)
      this.editForm.controls["lastname"].setValue(this.employee.lastname)
      this.editForm.controls["email"].setValue(this.employee.email)
    })

   
  }

  loadForm(){
    this.editForm = this.fb.group({
      firstname: this.fb.control(''),
      lastname:  this.fb.control(''),
      email:  this.fb.control('')
    })
  }



  submitUpdate(){
    const formData = new FormData();
    formData.append('id', this.id);
    formData.append('firstname', this.editForm.get('firstname')?.value);
    formData.append('lastname', this.editForm.get('lastname')?.value);
    formData.append('email', this.editForm.get('email')?.value);
    
   
    this.employee$ = this.service.updateEmployeeProfileById(this.id, formData).subscribe({
      next: () => {
        this.router.navigate(['/employeelist']);
      }
    });

    
  }
}
