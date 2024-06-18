import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';

import { AppComponent } from './app.component';
import { MainComponent } from './views/main.component';
import { SearchComponent } from './views/search.component';
import { CacheComponent } from './views/cache.component';
import { HttpClientModule } from '@angular/common/http';
import { ReactiveFormsModule } from '@angular/forms';
import { RouterModule } from '@angular/router';
import { GiphyService } from './giphy.service';
import { GiphyStore } from './views/giphy.store';

const appRoutes = [
  {path: '', component: MainComponent},
  {path: 'search', component: SearchComponent},
  {path: 'cache/:q', component: CacheComponent},
  // { path: '**', redirectTo: '/', pathMatch: 'full' }
  
]

@NgModule({
  declarations: [
    AppComponent,
    MainComponent,
    SearchComponent,
    CacheComponent
  ],
  imports: [
    BrowserModule, HttpClientModule, ReactiveFormsModule,
    RouterModule.forRoot(appRoutes, {useHash: true})

  ],
  providers: [GiphyService, GiphyStore],
  bootstrap: [AppComponent]
})
export class AppModule { }
