import { Component, OnDestroy, OnInit, inject } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { Subscription, debounceTime, from, map } from 'rxjs';
import { Customer } from './models';
import { HttpService } from './http.service';

@Component({
  selector: 'app-root',
  templateUrl: './app.component.html',
  styleUrl: './app.component.css'
})
export class AppComponent implements OnInit, OnDestroy{


  title = 'day34-obs';

  // private fb = inject(FormBuilder);
  constructor(private readonly fb: FormBuilder
    , private readonly httpSvc: HttpService) { }
 


  form!: FormGroup

  sub$!: Subscription

  status$!: Subscription
  formStatus: string = 'invalid'

  
  ngOnInit(): void {

    this.form = this.fb.group({
      name: this.fb.control('', [Validators.required, Validators.minLength(3)])
    })

  this.form.valueChanges.pipe(debounceTime(500),
                              map(value => {
                                return {...value, timeStamp: (new Date())}
                              }))
                        .subscribe({ // must sub to see on console log to see changes
                                next: value => {console.log(">>>> form value",value)},
                                error: err => {console.error(">>>> form error",err)},
                                complete: () => console.log(">>>> observe close")
                                })

this.form.statusChanges.subscribe(status => {
                                    console.log(">>>> form status",status)
                                  })
  }



  ngOnDestroy(): void {
    this.sub$.unsubscribe()
    this.status$.unsubscribe()
  }
 


  // process(){
  //   console.log(">>>> form value",this.form.value['name'])
    
  //   this.sub$ = this.httpSvc.getHttpBin().subscribe(
  //     result => {console.log(">>>> http bin result",result),
  //       this.sub$.unsubscribe()
  //   })}
    

  // handle promise with error
  // this.httpSvc.getHttpBinAsPromise(this.form.value.name)
  //   .then(
  //     result => {
  //       console.log(">>>> http bin result",result)
  //     }
  //   )

  const cus: Customer = {
    name: this.form.value['name'],
    email: this.form.value['email'] + '@gmail.com'
  }
  // this.sub$ = this.httpSvc.postHttpBin(cus).subscribe(
  //   result => {
  //     console.log(">>>> POST",result)
  //   }
  // )

  // this.httpSvc.postHttpBinAsPromise(cust).then((result : string) => {console.info('>>>)})

  // promise to observable
  this.sub$ = from(this.httpSvc.postHttpBinAsPromise(cust)).subscribe({
    next: value => console.info('>>>> promise to ob ' , value),
    error: err => console.error('>>>> promise error', err),
    complete: () => console.log('>>>> promise complete')
  
  })

    this.form.reset()
}}
