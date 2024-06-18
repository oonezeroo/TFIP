import { Component, Output } from '@angular/core';
import { OnDestroy, OnInit, inject } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { Subject, Subscription, debounceTime, map, tap } from 'rxjs';
import { Weather } from '../weather';
import { WeatherService } from '../weather.service';

@Component({
  selector: 'app-search',
  templateUrl: './search.component.html',
  styleUrl: './search.component.css'
})
export class SearchComponent implements OnInit, OnDestroy{

  form!: FormGroup

  sub$!: Subscription

  private readonly fb = inject(FormBuilder)
  private readonly weatherService =  inject(WeatherService)


  ngOnInit(): void {
    this.form = this.fb.group({
      city: this.fb.control('', [Validators.required, Validators.minLength(2)])
    })
  }

  weatherData: Weather[] = []

  process(){
    this.sub$ = this.weatherService.getWeatherByCity(this.form.value['city'])
                                   .subscribe({
                                    next: result => {this.weatherData = result, console.log("result", result)},
                                    error: err => console.error("err in fetching data", err),
                                    complete: () => console.log("data fetched successfully. Complete")
                                  })
    
  }


  ngOnDestroy(): void {
    this.sub$.unsubscribe()
  }
  


}
