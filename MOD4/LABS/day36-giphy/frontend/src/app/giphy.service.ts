import { HttpClient, HttpParams } from "@angular/common/http";
import { Injectable, inject } from "@angular/core";
import { SearchResult } from "./models";
import { firstValueFrom, map } from "rxjs";

@Injectable()
export class GiphyService {
    
    private readonly http = inject(HttpClient)

    search(q: string): Promise<SearchResult>{
        const params = new HttpParams().set('q', q)
        // convert string[] into SearchResult

        // Obs to Promise
        // return firstValueFrom (this.http.get<string[]>('/api/search', {params})
        // .pipe(
        //    map(urls => {
        //        return {
        //            q, urls,
        //            date: (new Date()).getTime()  
        //        } as SearchResult
        //    })
        // ))




        // promise to promise
        return firstValueFrom(
            this.http.get<string[]>('/api/search', { params })
          // ).then((urls) => {    /// same as below
          ).then((urls: string[]) => {
            return {
              q,
              urls,
              date: new Date().getTime(),
            } as SearchResult;
          });
        

        
    }
    
}