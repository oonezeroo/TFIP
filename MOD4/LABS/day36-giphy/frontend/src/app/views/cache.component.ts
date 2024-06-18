import { Component, OnInit, inject } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { GiphyStore } from './giphy.store';
import { Observable, map } from 'rxjs';
import { SearchResult } from '../models';

@Component({
  selector: 'app-cache',
  templateUrl: './cache.component.html',
  styleUrl: './cache.component.css'
})
export class CacheComponent implements OnInit{
  private readonly activatedRoute = inject(ActivatedRoute)
  private readonly giphyStore = inject(GiphyStore)
  // results$!: Observable<SearchResult> | undefined>
  results$!: Observable<SearchResult | undefined>

  q: string = ''
  ngOnInit(): void {
    this.q = this.activatedRoute.snapshot.params['q']

    this.results$ = this.giphyStore.getSavedSearchesByQ(this.q)

    // using pipe and filter/find method to find specific result
    // this.results$ = this.giphyStore.getFullSavedSearches.pipe(
    //   // map(searches => searches.filter(s => s.q == this.q ))
    //   map(searches => searches.find(s => s.q == this.q )) // this will return 1st q
    // )
  }

  // instead or doing here, we do another method closure in store



}
