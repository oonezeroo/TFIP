export type Task = { // instead of interface, can use type
  taskName: string
  dueDate: string
}
export type Project = {
  id: string
  projectName: string
  tasks: Task[]
}


export type ProjectInfo = {
  id: string
  projectName: string
  taskCount: number
}



// projects: Dexie.Table<ProjectRepo, Strin>
// this.version.stores({
//   projects: 'id'
// })




// component store we create ouerself
export interface ProjectDatabase {
  project: Project[]
}