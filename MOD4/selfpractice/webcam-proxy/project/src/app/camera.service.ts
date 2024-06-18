import { HttpClient } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';
import { Observable } from 'rxjs';
import { uploads } from './models';

@Injectable({
  providedIn: 'root'
})
export class CameraService {

constructor(private readonly http: HttpClient){}
  imageData:string = ""

  upload(formData: FormData):Observable<any>{
   return this.http.post(`http://localhost:8080/api/upload`, formData)

  }

  getAll():Observable<uploads[]>{
    return this.http.get<uploads[]>(`http://localhost:8080/api/list`)
  }

  getOne(id: string):Observable<any>{
    return this.http.get(`http://localhost:8080/api/list/${id}`)
  }
}
