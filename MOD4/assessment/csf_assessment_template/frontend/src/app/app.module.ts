import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';

import { AppComponent } from './app.component';
import { MainComponent } from './views/main.component';
import { PictureComponent } from './views/picture.component';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { HttpClientModule } from '@angular/common/http';
import { RouterModule, Routes } from '@angular/router';
import { WebcamModule } from 'ngx-webcam';
import { UploadService } from './upload.service';
import { leavePicture } from './guard';



const appRoutes: Routes = [
  {path: '', component: MainComponent},
  {path: 'image', component: PictureComponent}, //, canDeactivate: [leavePicture]
  {path: '**', redirectTo: '', pathMatch: 'full'}
]


@NgModule({
  declarations: [
    AppComponent, MainComponent, PictureComponent
  ],
  imports: [
    BrowserModule,
    FormsModule, ReactiveFormsModule,
    HttpClientModule,
    RouterModule.forRoot(appRoutes, {useHash: true}),
    WebcamModule
  ],
  providers: [UploadService],
  bootstrap: [AppComponent]
})
export class AppModule { }
