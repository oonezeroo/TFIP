import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';

import { AppRoutingModule } from './app-routing.module';
import { AppComponent } from './app.component';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { HttpClientModule } from '@angular/common/http';
import { RouterModule, Routes } from '@angular/router';
import { FormComponent } from './components/form.component';
import { EmployeeServiceService } from './employee-service.service';
import { EmployeeListComponent } from './components/employee-list.component';
import { EmployeeDetailsComponent } from './components/employee-details.component';
import { UpdateProfileComponent } from './components/update-profile.component';


const appRoutes: Routes = [
  { path: '', component: FormComponent },
  { path: 'employee-list', component: EmployeeListComponent },
  { path: 'employee/:id', component: EmployeeDetailsComponent },
  { path: 'employee/update/:id', component: UpdateProfileComponent},
  { path: '**', redirectTo: '', pathMatch: 'full' }
];

@NgModule({
  declarations: [
    AppComponent,
    FormComponent,
    EmployeeListComponent,
    EmployeeDetailsComponent,
    UpdateProfileComponent
  ],
  imports: [
    BrowserModule,
    AppRoutingModule,
    FormsModule, ReactiveFormsModule,
    HttpClientModule,
    RouterModule.forRoot(appRoutes, {useHash: true})
  ],
  providers: [EmployeeServiceService],
  bootstrap: [AppComponent]
})
export class AppModule { }
