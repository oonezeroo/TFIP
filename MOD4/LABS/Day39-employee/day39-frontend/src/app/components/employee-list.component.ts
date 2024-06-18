import { Component, OnInit, inject } from '@angular/core';
import { EmployeeServiceService } from '../employee-service.service';
import { Subscription } from 'rxjs';
import { employees } from '../models';
import { Router } from '@angular/router';

@Component({
  selector: 'app-employee-list',
  templateUrl: './employee-list.component.html',
  styleUrl: './employee-list.component.css'
})
export class EmployeeListComponent implements OnInit{

  private readonly service = inject(EmployeeServiceService)
  private readonly router = inject(Router)


  employees$!: Subscription;

  employees: employees[] = [];

  employee?: employees;
  

  ngOnInit(): void {
    this.loadEmployeeList();    
  }

  loadEmployeeList(){
    this.employees$ = this.service.getAll().subscribe(data => {
      console.log(">>>employeelist: " + data);
      this.employees = data
    });
  }

  viewprofile(id: string) {
    this.router.navigate([`/employee/${id}`]);
  }

  deleteEmployee(id: string){
    this.service.deleteEmployeeById(id).subscribe(() => {
      this.loadEmployeeList();
    })
  }

  updateEmployee(id: string){
    this.router.navigate([`/employee/update/${id}`]);
  }


}
