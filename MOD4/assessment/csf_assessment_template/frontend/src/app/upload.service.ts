import { HttpClient } from "@angular/common/http";
import { Injectable } from "@angular/core";
import { Observable } from "rxjs";


@Injectable({
  providedIn: 'root'
})
export class UploadService {

  // TODO: Task 3.
  // You may add add parameters to the method
  

  constructor(private readonly http: HttpClient){}
  imageData:string = ""

  upload(formData: FormData):Observable<any>{
   return this.http.post(`https://joyful-adaptation-production.up.railway.app/api/image/upload`, formData)

  }

 
}
