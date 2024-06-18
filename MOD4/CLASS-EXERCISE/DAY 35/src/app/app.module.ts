import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';

import { AppComponent } from './app.component';
import { RouterModule, Routes } from '@angular/router';
import { MainComponent } from './views/main.component';
import { CatComponent } from './views/cat.component';
import { DogComponent } from './views/dog.component';
import { PolarbearComponent } from './views/polarbear.component';
import { PolarBearService } from './polarbear.service';
import { enterPolarBear, leavePolarBear } from './views/guards';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

const appRoutes: Routes = [
  // every route is an obj
  {path: '', component: MainComponent},
  {path: 'cat', component: CatComponent},
  {path: 'dog/:breed', component: DogComponent},
  {path: 'polarbear', component: PolarbearComponent, canActivate: [enterPolarBear], canDeactivate: [leavePolarBear]},
  // wild card as last route
  {path: '**', redirectTo: '', pathMatch: 'full'}
]

@NgModule({
  declarations: [
    AppComponent,
    MainComponent,
    CatComponent,
    DogComponent,
    PolarbearComponent
  ],
  imports: [
    BrowserModule,
    RouterModule.forRoot(appRoutes),
    FormsModule, ReactiveFormsModule
  ],
  providers: [PolarBearService],
  bootstrap: [AppComponent]
})
export class AppModule { }
