import { ComponentStore } from "@ngrx/component-store";

import { Injectable } from "@angular/core";
import { Observable, map, switchMap } from "rxjs";
import { SearchResultSlice, uploads } from "../models";




const INIT_VALUE: SearchResultSlice = {
    results: []
  }

@Injectable()
export class CameraStore extends ComponentStore<SearchResultSlice>{

    constructor() { super(INIT_VALUE) }

    readonly uploads$: Observable<uploads[]> = this.select(state => state.results)
    
  readonly saveResult = this.updater<uploads>(
    (currStore: SearchResultSlice, results: uploads) => {
      const newStore: SearchResultSlice = { ...currStore }
      newStore.results.push(results)
      return newStore
    }
  )



  readonly getFullUploadsList = this.select<uploads[]>(
    (currStore: SearchResultSlice) => currStore.results
  )


//   readonly getUploadById = this.effect<number>((uploadId$: Observable<number>) =>
//     uploadId$.pipe(
//         switchMap((id: number) =>
//             this.select(state => state.results).pipe(
//                 map(results => results.find(upload => upload.id === id))
//             )
//         )
//     )
// );

readonly getUploadById = (id: string): Observable<uploads | undefined> => 
  this.select(state => state.results.find(upload => upload.id === id));

}