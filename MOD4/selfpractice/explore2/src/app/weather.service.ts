import { Injectable, inject } from '@angular/core';
import { Observable, firstValueFrom, map } from 'rxjs';
import { Weather } from './models';
import { HttpClient, HttpParams } from '@angular/common/http';

@Injectable()
export class WeatherService {
  private readonly http = inject(HttpClient);

  getWeather(city: string): Observable<Weather[]> {
    const params = new HttpParams()
      .set('q', city)
      .set('appid', '7b9a19bd09a4a01e4de11002230e384d');

    return this.http
      .get<Weather[]>('https://api.openweathermap.org/data/2.5/weather', {
        params,
      })
      .pipe(
        map((result: any) =>
          (result['weather'] as any[]).map((value) => {
            return {
              id: value['id'],
              icon: value['icon'],
              main: value['main'],
              description: value['description'],
            } as Weather;
          })
        )
      );
  }


  getWeatherAsPromise(city: string): Promise<Weather[]> {
    const params = new HttpParams()
    .set('q', city)
    .set('appid', '7b9a19bd09a4a01e4de11002230e384d');

    return firstValueFrom(
      this.http
      .get<Weather[]>('https://api.openweathermap.org/data/2.5/weather', {
        params,
      })
      .pipe(
        map((result: any) =>
          (result['weather'] as any[]).map((value) => {
            return {
              id: value['id'],
              icon: value['icon'],
              main: value['main'],
              description: value['description'],
            } as Weather;
          })
        )
      )
    )
  }



}
