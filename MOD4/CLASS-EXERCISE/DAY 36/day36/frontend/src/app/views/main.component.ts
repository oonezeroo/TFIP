import { Component, OnInit, inject } from '@angular/core';
import { ProjectRepo } from '../project.repo';
import { ProjectInfo } from '../models';
import { ProjectService } from '../project.service';
import { ProjectStore } from '../project.store';
import { Observable } from 'rxjs';

@Component({
  selector: 'app-main',
  templateUrl: './main.component.html',
  styleUrl: './main.component.css'
})
export class MainComponent implements OnInit{

  private readonly projectRepo = inject(ProjectRepo)
  private readonly projectService = inject(ProjectService)
  private readonly projectStore = inject(ProjectStore)

  // arr of projects
  projectInfo: ProjectInfo[] = []
  projectInfoP$!: Promise<ProjectInfo[]>
  projectInfoO$!: Observable<ProjectInfo[]>


ngOnInit(): void {
  this.projectInfoO$ = this.projectStore.getProjectInfo

}


  // ngOnInit(): void {
    // this.projectRepo.project.toArray() // return a promise
    //   .then(projects => { 
    //     this.projectInfo = projects.map(p => { 
    //       return {
    //         projectName: p.projectName,
    //         taskCount: p.tasks.length,
    //         id: p.id
    //       } as ProjectInfo // becomes obj of promise
    //     })
    //   })

    
    // this.projectRepo.project.toArray() // return a promise
    // .then(projects => { 
    //   return projects.map(p => { 
    //     return {
    //       projectName: p.projectName,
    //       taskCount: p.tasks.length,
    //       id: p.id
    //     } as ProjectInfo // becomes obj of promise
    //   })
    // })

  //   this.projectInfo$ = this.getProjects()
  //   this.projectRepo.projectCount()
    
  // }

  persist(){
    // project from storage
    this.projectRepo.project.toArray()
      .then(projects => {
        this.projectService.save(projects)
      })
      // .then(this.projectService.save())
      .then(
        results => {
          console.info('>>>> results: ', results)
        }
      ).catch (error => {
        console.error('>>>> error: ', error)
      })  
  }

  deleteProject(proId: string) {
    this.projectRepo.project.delete(proId) // return a promise
      .then(result => {
        console.info('>>>> deleted: ', result)
        this.projectRepo.projectCount()
        return this.getProjects()
      })
}


private getProjects(): Promise<ProjectInfo[]> {
  return this.projectRepo.project.toArray() // return a promise
    .then(projects => { 
      return projects.map(p => { 
        return {
          projectName: p.projectName,
          taskCount: p.tasks.length,
          id: p.id
        } as ProjectInfo // becomes obj of promise
      })
    })

}
}