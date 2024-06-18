import { Component, OnInit, inject } from '@angular/core';
import { ProjectRepo } from './project.repo';
import { Observable } from 'rxjs';
import { ProjectStore } from './project.store';

@Component({
  selector: 'app-root',
  templateUrl: './app.component.html',
  styleUrl: './app.component.css'
})
export class AppComponent implements OnInit{
  private readonly projectRepo = inject(ProjectRepo)
  private readonly projectStore = inject(ProjectStore)
  count$!: Observable<number>

  // ngOnInit(): void {
  //   // this.projectRepo.projectCount()
  //   this.projectRepo.projectCount()

  // }



  ngOnInit(): void {
    // this.projectRepo.projectCount()
    this.count$ = this.projectRepo.onCount.asObservable()

  }
  title = 'frontend';
}
