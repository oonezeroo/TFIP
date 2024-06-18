import { HttpClient, HttpParams } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';
import { employee } from './models';
import { Observable, firstValueFrom } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class EmployeeService {

  private readonly http = inject(HttpClient)
 
  saveEmployee(formData: FormData): Observable<employee>{
    return this.http.post<employee>('https://fearless-adaptation-production.up.railway.app/api/submit', formData)
  }

  getAll(): Observable<employee[]>{
    return this.http.get<employee[]>('https://fearless-adaptation-production.up.railway.app/api/employeelist')
  }

  getEmployeeById(id: string): Observable<employee[]>{
    return this.http.get<employee[]>(`https://fearless-adaptation-production.up.railway.app/api/employee/${id}`)
  }

  deleteEmployeeById(id: string): Observable<boolean>{
    return this.http.delete<boolean>(`https://fearless-adaptation-production.up.railway.app/api/employee/delete/${id}`)
  }

  updateEmployeeProfileById(id: string, formData: FormData):Observable<boolean>{
    return this.http.put<boolean>(`https://fearless-adaptation-production.up.railway.app/api/employee/update/${id}/submit`, formData)
  }



}
