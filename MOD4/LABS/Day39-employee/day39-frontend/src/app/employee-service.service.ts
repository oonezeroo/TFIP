import { HttpClient } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';

import { Observable } from 'rxjs';
import { employees } from './models';

@Injectable({
  providedIn: 'root'
})
export class EmployeeServiceService {

  private readonly http = inject(HttpClient);

  save(formData: FormData): Observable<any> {
      return this.http.post('https://motivated-ambition-production.up.railway.app/api/submit', formData);
  }


  getAll(): Observable<employees[]>{
    return this.http.get<employees[]>('https://motivated-ambition-production.up.railway.app/api/employeelist');
  }

  getEmployeeById(id: string): Observable<employees[]>{
    return this.http.get<employees[]>('https://motivated-ambition-production.up.railway.app/api/employee/' + id);
  }

  deleteEmployeeById(id: string): Observable<void>{
    return this.http.delete<void>('https://motivated-ambition-production.up.railway.app/api/employee/delete/' + id);
  }

  updateEmployeeById(id: string, formData: FormData): Observable<any>{
    return this.http.put(`https://motivated-ambition-production.up.railway.app/api/employee/update/${id}/submit`, formData);
  }

}
