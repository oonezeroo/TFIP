import { HttpClient, HttpParams } from "@angular/common/http";
import { Injectable, inject } from "@angular/core";
import { Observable, map, tap } from "rxjs";
import { Weather } from "./weather";

@Injectable()
export class WeatherService {

    private readonly http = inject(HttpClient)

    getWeatherByCity(city: string){


        // Observable method
        const params = new HttpParams().set("q", city)
                                       .set("appid", "7b9a19bd09a4a01e4de11002230e384d")
        
        return this.http.get<Weather[]>("https://api.openweathermap.org/data/2.5/weather", {params})
                        .pipe(
                            map((result: any) => (result['weather'] as any[])
                            .map(value => { return {
                                 icon: value['icon'], 
                                 main: value['main'], description: value['description'] } as Weather}
                                )),
                            tap(result => { console.log(">>> in tap ", result) })
                        )
                        
    }
}