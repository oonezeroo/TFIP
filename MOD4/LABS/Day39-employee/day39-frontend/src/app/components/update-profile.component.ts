import { Component, OnInit, inject } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { EmployeeServiceService } from '../employee-service.service';
import { Subscription } from 'rxjs';

@Component({
  selector: 'app-update-profile',
  templateUrl: './update-profile.component.html',
  styleUrl: './update-profile.component.css'
})
export class UpdateProfileComponent implements OnInit{

  private readonly fb = inject(FormBuilder)
  private readonly routes = inject(ActivatedRoute)
  private readonly router = inject(Router)
  private readonly service = inject(EmployeeServiceService)

  editForm!: FormGroup;
  id: string = ''
  employee$!: Subscription;

  ngOnInit(): void {
    this.id = this.routes.snapshot.params['id'];
    this.loadForm()

    this.service.getEmployeeById(this.id).subscribe(data => {
      const employee = data[0]
      console.log(employee.firstname + "DATA::::")
      
      this.editForm.controls["firstname"].setValue(employee.firstname)
      this.editForm.controls["lastname"].setValue(employee.lastname)
      this.editForm.controls["email"].setValue(employee.email)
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
    
   
    this.employee$ = this.service.updateEmployeeById(this.id, formData).subscribe({
      next: () => {
        this.router.navigate(['/employee-list']);
      }
    });

    
  }

}
