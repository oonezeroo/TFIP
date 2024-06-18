import { Injectable } from "@angular/core";
import Dexie from "dexie";
import { Project } from "./models";
import { Subject } from "rxjs";

@Injectable()
export class ProjectRepo extends Dexie{
    
    // project table
    project!: Dexie.Table<Project, string> // format we storing <obj, string>

    onCount = new Subject<number>()

    // create tables
    constructor(){
        super('projectDB')



        // create db
        this.version(1).stores({
            // store is your connection
            project: 'id'
        })

        this.project = this.table('project')
        
    }
    projectCount(): Promise<number> {
        return this.project.toArray()
            .then(projects => 
            {this.onCount.next(projects.length)
                return projects.length}
            )
    }
    

}