import { Injectable } from "@angular/core";
import { Project, ProjectDatabase, ProjectInfo } from "./models";
import { ComponentStore } from "@ngrx/component-store";


const INIT_DB: ProjectDatabase = {
    project: []
}
@Injectable()
export class ProjectStore extends ComponentStore<ProjectDatabase>{
    constructor(){
        super(INIT_DB)
    }



    // updaters
    // create a method to update the store
    readonly addNewProject = this.updater<Project>(
        (currStore: ProjectDatabase, newProject: Project) => {
            // how do I add newProject to store??
            //copy old store to new store
            const newStore: ProjectDatabase = {...currStore}
            newStore.project.push(newProject)
            return newStore
            // DO NOT UPDATE EXISTING/CURRENT STORE
        }
    )


    readonly getProjectInfo = this.select<ProjectInfo[]>(
        (currStore: ProjectDatabase) => {
            // how do I return ProjectInfo[]
            return currStore.project.map(project => {
                return {
                    projectName: project.projectName,
                    taskCount: project.tasks.length,
                    id: project.id
                } as ProjectInfo
            } 
        
    )
}
)
}