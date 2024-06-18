import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';

import { AppRoutingModule } from './app-routing.module';
import { AppComponent } from './app.component';
import { UploadComponent } from './views/upload/upload.component';
import { CameraComponent } from './views/camera/camera.component';
import { CameraService } from './camera.service';
import { CameraStore } from './camera.store';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { HttpClientModule } from '@angular/common/http';
import { RouterModule, Routes } from '@angular/router';
import { WebcamModule } from 'ngx-webcam';
import { ViewComponent } from './views/view/view.component';

import { OneComponent } from './views/one/one.component';

const appRoutes: Routes = [
  {path: '', component: CameraComponent},
  {path: 'upload', component: UploadComponent},
  {path: 'list', component: ViewComponent},
  {path: 'list/:id', component: OneComponent},
  {path: '**', redirectTo: '', pathMatch: 'full'}
]

@NgModule({
  declarations: [
    AppComponent,
    UploadComponent,
    CameraComponent,
    ViewComponent,
    
    OneComponent
   

  ],
  imports: [
    BrowserModule,
    AppRoutingModule,
    FormsModule, ReactiveFormsModule,
    HttpClientModule,
    RouterModule.forRoot(appRoutes),
    WebcamModule
  ],
  providers: [CameraService, CameraStore],
  bootstrap: [AppComponent]
})
export class AppModule { }
