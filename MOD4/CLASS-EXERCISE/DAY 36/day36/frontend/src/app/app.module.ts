import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';

import { AppComponent } from './app.component';
import { MainComponent } from './views/main.component';
import { TaskComponent } from './views/task.component';
import {RouterModule, Routes} from '@angular/router';
import {ReactiveFormsModule} from '@angular/forms';
import { ProjectRepo } from './project.repo';
import { HttpClientModule, provideHttpClient } from '@angular/common/http';
import { ProjectService } from './project.service';

const appRoutes: Routes = [
  { path: '', component: MainComponent },
  { path: 'task', component: TaskComponent },
  { path: '**', redirectTo: '/', pathMatch: 'full' }
]

@NgModule({
  declarations: [
    AppComponent,
    MainComponent, TaskComponent
  ],
  imports: [
    BrowserModule, ReactiveFormsModule, HttpClientModule,// will still work
    RouterModule.forRoot(appRoutes)
  ],
  providers: [ProjectRepo, ProjectService],
  bootstrap: [AppComponent]
})
export class AppModule { }
