import { HttpClient } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';
import { Observable } from 'rxjs';
import { archive } from './model';

@Injectable({
  providedIn: 'root'
})
export class ArchiveService {

  private readonly http = inject(HttpClient)

  url: string = "http://localhost:8080/api/"

  save(formData: FormData): Observable<any>{
    return this.http.post(this.url.concat("submit"), formData)
  }

  getAll():Observable<archive[]>{
    return this.http.get<archive[]>(this.url.concat("archive"))
  }

  getRecord(_id: string): Observable<archive[]>{
    return this.http.get<archive[]>(this.url.concat(`archive/${_id}`))
  }

  
}
