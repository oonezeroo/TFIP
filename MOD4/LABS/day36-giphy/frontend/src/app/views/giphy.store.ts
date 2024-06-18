import { Injectable } from "@angular/core";
import { ComponentStore } from "@ngrx/component-store";
import { SearchResult, SearchResultSlice } from "../models";


const INIT_VALUE: SearchResultSlice = {results: []}
@Injectable()
export class GiphyStore extends ComponentStore<SearchResultSlice>{ 
    constructor() {
        super(INIT_VALUE)
    }


    // create updater/ reducer
    readonly saveResult = this.updater<SearchResult>(
        (currState: SearchResultSlice, result: SearchResult) => {
            // create new copy of the store
            const newStore: SearchResultSlice = {...currState, }
            newStore.results.push(result)
            return newStore
        }     
    )


       // query/ selector
       readonly getSavedSearches = this.select<string[]>(
        (currStore: SearchResultSlice) => {
            return currStore.results.map(result => result.q)
        }
    )

    //create a closure
    // qText is free variable
    readonly getSavedSearchesByQ = (qText: string) => { 
       return this.select<SearchResult | undefined>(
            (currStore: SearchResultSlice) => currStore.results.find(s => s.q == qText) 
        )
    }

    readonly getSavedSearchesByQ2 = (qText: string) => this.select<SearchResult | undefined>(
             (currStore: SearchResultSlice) => currStore.results.find(s => s.q == qText) 
         )
     


    readonly getCachedResultcount = this.select<number>(
        (currStore: SearchResultSlice) => currStore.results.length
    )

    // returning all results
    readonly getFullSavedSearches = this.select<SearchResult[]>(
        (currStore: SearchResultSlice) => currStore.results
    )


    
}