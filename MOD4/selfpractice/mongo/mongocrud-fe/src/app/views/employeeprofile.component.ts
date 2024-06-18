import { Component, OnInit, inject } from '@angular/core';
import { DexieService } from '../dexie.service';
import { employee, employeeInfo } from '../models';
import { PromiseExtended } from 'dexie';
import { ActivatedRoute, Router } from '@angular/router';

@Component({
  selector: 'app-employeeprofile',
  templateUrl: './employeeprofile.component.html',
  styleUrl: './employeeprofile.component.css'
})
export class EmployeeprofileComponent implements OnInit{

  private readonly dexieService = inject(DexieService)
  private readonly routes = inject(ActivatedRoute)

  _id: string = ''
  employee!: employee | undefined;

  ngOnInit(): void {
    this._id = this.routes.snapshot.params['id'];
    console.log("id", this._id)
    this.getEmployee(this._id).then(result => this.employee = result)
    
  }


  getEmployee(id: string){
    
    return this.dexieService.employee.toArray()
    .then(entries => {
      console.log('Database entries:', entries);

      for (const entry of entries) {
        if (entry.employeelist && entry.employeelist.length > 0) { // Check if employeelist exists and has elements
          const employee = entry.employeelist.find(e => e._id === id);
          if (employee) {
            console.log('Found employee:', employee);
            return employee;
          }
        }
      }
      console.log('No employee found with id:', id);
      return undefined;
    })
      }
  }

