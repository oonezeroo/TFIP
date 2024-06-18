import { HttpClient, HttpParams } from "@angular/common/http";
import { Injectable, inject } from "@angular/core";
import { movie } from "./Models";

@Injectable()
export class MovieService{

    private readonly http = inject(HttpClient);

    searchMovie(q: string) {
        const params = new HttpParams().set('q', q)
        return this.http.get<movie>('http://localhost:8080/api/movies', {params})
    }

    

}