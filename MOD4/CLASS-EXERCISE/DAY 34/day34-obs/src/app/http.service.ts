import { HttpClient, HttpHeaders, HttpParams } from "@angular/common/http";
import { Injectable, inject } from "@angular/core";
import { Observable, firstValueFrom, lastValueFrom, map } from "rxjs";
import { Customer } from "./models";

// @Injectable({
//     providedIn: 'root'
// })
@Injectable()
export class HttpService {

    private readonly http = inject(HttpClient)
    
    // constructor(private readonly http: HttpClient ) { }

    // OBS
    // getHttpBin(name = 'abc'): Observable<any>{
    //     const queryParam = new HttpParams().set('name', name).set('timestamp', new Date().toISOString())
    //     const httpHeaders = new HttpHeaders().set('X-MY-HEAD', 'fred')
    //     return this.http.get<any>('https://httpbin.org/get', {params: queryParam, headers: httpHeaders})
    // }


    // CONVERT INTO PROMISE
    getHttpBin(name = 'abc'): Promise<any>{
        const queryParam = new HttpParams().set('name', name).set('timestamp', new Date().toISOString())
        const httpHeaders = new HttpHeaders().set('X-MY-HEAD', 'fred')
        return lastValueFrom(this.http.get<any>('https://httpbin.org/get', {params: queryParam, headers: httpHeaders})
    )
    }


    postHttpBin(cust:Customer){
        const headers = new HttpHeaders().set('Content-Type', 'application/json').set('X-MY-HEAD', 'fred')
        return this.http.post<any>('https://httpbin.org/post', cust) // pass in the payload
    }

    postHttpAsPromise(cust: Customer){
        const headers = new HttpHeaders().set('Content-Type', 'application/x-www-form-urlencoded')
        // <input type="text" name="name" value="fred"> <input type="text" name="email" value="fred@gmail.com">

        const fields = new HttpParams().set('name', cust.name).set('email', cust.email)

        return firstValueFrom<string>(
            this.http.post<any>('https://httpbin.org/post', fields.toString(), {headers: headers}).pipe(
                map(result => result['data'])
            )
        )
    }
}
