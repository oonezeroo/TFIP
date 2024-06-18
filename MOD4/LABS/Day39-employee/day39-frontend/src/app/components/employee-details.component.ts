import { Component, OnInit, inject } from '@angular/core';
import { employees } from '../models';
import { EmployeeServiceService } from '../employee-service.service';
import { ActivatedRoute, Router } from '@angular/router';

@Component({
  selector: 'app-employee-details',
  templateUrl: './employee-details.component.html',
  styleUrl: './employee-details.component.css'
})
export class EmployeeDetailsComponent implements OnInit{


  private readonly router = inject(Router);
  private readonly routes = inject(ActivatedRoute);
  private readonly service = inject(EmployeeServiceService);
  

  employee: employees[] = [];
  id!: string;

  ngOnInit(): void {
    this.id = this.routes.snapshot.params['id'];
    this.service.getEmployeeById(this.id).subscribe(data => this.employee = data);
  }

}
