import { Component, OnDestroy, OnInit, inject } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { Observable, Subscription } from 'rxjs';
import { GamesService } from '../games.service';
import { Comment } from '../models';

@Component({
  selector: 'app-comment',
  templateUrl: './comment.component.html',
  styleUrl: './comment.component.css'
})
export class CommentComponent implements OnInit, OnDestroy{

  id: number = 0

  q: string = ''

  comments$!: Observable<Comment>

  sub$!: Subscription;

  private readonly router = inject(Router)
  private readonly activatedRoute = inject(ActivatedRoute)
  private readonly gameSvc = inject(GamesService)


  ngOnInit(): void {
    this.q = this.activatedRoute.snapshot.queryParams['q']
    this.id = parseInt(this.activatedRoute.snapshot.params['id'])
    this.comments$ = this.gameSvc.showCommentById((this.id))
  }


  
  ngOnDestroy(): void {
    
  }


}
