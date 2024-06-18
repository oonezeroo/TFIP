import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';

import { AppRoutingModule } from './app-routing.module';
import { AppComponent } from './app.component';
import { View0Component } from './views/view0/view0.component';
import { View1Component } from './views/view1/view1.component';
import { View2Component } from './views/view2/view2.component';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { HttpClientModule } from '@angular/common/http';
import { RouterModule, Routes } from '@angular/router';
import { ArchiveService } from './archive.service';

const appRoutes: Routes = [
  {path: '', component: View1Component},
  {path: 'archive/:id', component: View2Component},
  {path: 'list', component: View0Component},
  {path:'**', redirectTo: '', pathMatch: 'full'}
]

@NgModule({
  declarations: [
    AppComponent,
    View0Component,
    View1Component,
    View2Component
  ],
  imports: [
    BrowserModule,
    AppRoutingModule,
    FormsModule, ReactiveFormsModule,
    HttpClientModule,
    RouterModule.forRoot(appRoutes, { useHash: true})
  ],
  providers: [ArchiveService],
  bootstrap: [AppComponent]
})
export class AppModule { }
