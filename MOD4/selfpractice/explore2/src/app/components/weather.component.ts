import { Component, OnDestroy, OnInit, inject } from '@angular/core';
import { WeatherService } from '../weather.service';
import { Subscription } from 'rxjs';
import { Weather } from '../models';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { HttpErrorResponse } from '@angular/common/http';

@Component({
  selector: 'app-weather',
  templateUrl: './weather.component.html',
  styleUrl: './weather.component.css'
})
export class WeatherComponent implements OnInit{
  

  private readonly weatherSvc = inject(WeatherService)
  private readonly fb = inject(FormBuilder)
  form!: FormGroup;

  sub$!: Subscription;

  q: string = ''

  protected weatherDataP$!: Promise<Weather[]>

  ngOnInit(): void {
    this.form = this.fb.group({
      q: this.fb.control('', [Validators.required])
    })
    
  }



  // getWeather() {
  //   const city = this.form.value['q']
  //   this.weatherSvc.getWeather(city).subscribe(
  //     result => {this.weatherData = result}
      
  //   )
  //   this.form.reset()
  // } 


  // ngOnDestroy(): void {
  //   this.sub$.unsubscribe()
  //   this.form.reset()
  // }


  getWeatherAsPromise(){
    const city = this.form.value['q']
    console.log(`seatching for ${city}`)
    this.weatherSvc.getWeatherAsPromise(city).then(
      result => {this.weatherDataP$ = Promise.resolve(result)}
    ).catch(
      (error: HttpErrorResponse) => { console.error("error"); this.weatherDataP$ = Promise.reject(error)}
     
    )
      
  }

}
