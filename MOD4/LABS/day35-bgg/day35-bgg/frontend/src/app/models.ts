export interface GameInfo {
  gameId: number
  name: string
}


export interface Comment {
  name: string;
  year: number;
  url: string;
  image: string;
  rating: number;
  ranking: number;
  comments: Comment[];
 
}