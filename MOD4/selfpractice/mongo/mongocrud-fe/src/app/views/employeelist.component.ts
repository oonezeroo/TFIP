import { Component, OnDestroy, OnInit, inject } from '@angular/core';
import { employee, employeeDexieModel} from '../models';
import { EmployeeService } from '../employee.service';
import { DexieService } from '../dexie.service';
import { Subscription } from 'rxjs';
import { Router } from '@angular/router';
import { v4 as uuidv4 } from 'uuid';


@Component({
  selector: 'app-employeelist',
  templateUrl: './employeelist.component.html',
  styleUrl: './employeelist.component.css'
})
export class EmployeelistComponent implements OnInit, OnDestroy{
 

  private readonly service = inject(EmployeeService)
  private readonly dexieService = inject(DexieService)
  private readonly router = inject(Router)

  employees: employee[] = []
  sub$!: Subscription

  

  ngOnInit(): void {
    this.loadEmployeeList()
    
    
  }

  loadEmployeeList() {
    this.sub$ = this.service.getAll().subscribe({
      next: result => {
        this.employees = result;
        

        const employeeDexieModel: employeeDexieModel = {
          id: uuidv4().substring(0, 4),
          employeelist: this.employees,
          timestamp: Date.now()
        };

        console.log('>>>>> save to indexdb', employeeDexieModel);
        this.dexieService.employee.add(employeeDexieModel)
          .then(() => console.log('Employee list saved successfully'))
          .catch(error => console.error('Failed to save employee list', error));
      },
      error: err => console.error('Failed to load employee list', err)
    });
  }


  viewprofile(id: string){
    this.router.navigate(['/employee', id])
  }
  deleteEmployee(id: string){
    this.service.deleteEmployeeById(id).subscribe(() => this.loadEmployeeList())
  }
  updateEmployee(id: string){
    this.router.navigate(['/employee/update', id])
  }


  ngOnDestroy(): void {
    this.sub$.unsubscribe()
  }
}

    
    
  



