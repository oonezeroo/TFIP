import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';

import { AppRoutingModule } from './app-routing.module';
import { AppComponent } from './app.component';
import { Bedroom1Component } from './components/bedroom1.component';
import { Bedroom2Component } from './components/bedroom2.component';
import { HttpClientModule } from '@angular/common/http';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { RouterModule } from '@angular/router';


const appRoutes = [
  { path: '', component: Bedroom1Component },
  { path: 'bedroom2', component: Bedroom2Component }
]

@NgModule({
  declarations: [
    AppComponent,
    Bedroom1Component,
    Bedroom2Component,
    
  ],
  imports: [
    BrowserModule,
    AppRoutingModule,
    HttpClientModule,
    FormsModule, ReactiveFormsModule,
    RouterModule.forRoot(appRoutes)
  ],
  providers: [],
  bootstrap: [AppComponent]
})
export class AppModule { }
