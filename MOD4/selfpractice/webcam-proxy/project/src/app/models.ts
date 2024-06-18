import { SafeUrl } from "@angular/platform-browser";



export type uploads = {
    id: string
    name: string
    comments: string
    image: string
}

export interface SearchResultSlice{
    results: uploads[]
}