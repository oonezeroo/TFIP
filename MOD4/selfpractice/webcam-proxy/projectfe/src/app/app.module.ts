import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';

import { AppRoutingModule } from './app-routing.module';
import { AppComponent } from './app.component';
import { CameraComponent } from './views/camera/camera.component';
import { ViewComponent } from './views/view/view.component';
import { UploadComponent } from './views/upload/upload.component';
import { OneComponent } from './views/one/one.component';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { HttpClientModule } from '@angular/common/http';
import { WebcamModule } from 'ngx-webcam';
import { RouterModule, Routes } from '@angular/router';
import { CameraService } from './service/camera.service';
import { CameraStore } from './service/camera.store';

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
    CameraComponent,
    ViewComponent,
    UploadComponent,
    OneComponent
  ],
  imports: [
    BrowserModule,
    AppRoutingModule,
    FormsModule, ReactiveFormsModule,
    HttpClientModule,
    WebcamModule,
    RouterModule.forRoot(appRoutes)
  ],
  providers: [CameraService, CameraStore],
  bootstrap: [AppComponent]
})
export class AppModule { }
