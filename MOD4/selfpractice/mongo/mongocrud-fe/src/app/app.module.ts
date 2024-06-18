import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';

import { AppRoutingModule } from './app-routing.module';
import { AppComponent } from './app.component';
import { FormComponent } from './views/form.component';
import { EmployeelistComponent } from './views/employeelist.component';
import { EmployeeprofileComponent } from './views/employeeprofile.component';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { HttpClientModule } from '@angular/common/http';
import { RouterModule, Routes } from '@angular/router';
import { EmployeeService } from './employee.service';
import { DexieService } from './dexie.service';
import { UpdateprofileComponent } from './views/updateprofile.component';

const appRoutes: Routes = [
  {path: '', component: FormComponent},
  {path: 'employeelist', component: EmployeelistComponent},
  {path: 'employee/:id', component: EmployeeprofileComponent},
  {path: 'employee/update/:id', component: UpdateprofileComponent},
  {path: '**', redirectTo: '', pathMatch: 'full'}
]

@NgModule({
  declarations: [
    AppComponent,
    FormComponent,
    EmployeelistComponent,
    EmployeeprofileComponent,
    UpdateprofileComponent
  ],
  imports: [
    BrowserModule,
    AppRoutingModule,
    FormsModule, ReactiveFormsModule,
    HttpClientModule,
    RouterModule.forRoot(appRoutes, {useHash: true})
  ],
  providers: [EmployeeService, DexieService],
  bootstrap: [AppComponent]
})
export class AppModule { }
