import { Component, OnInit } from '@angular/core';
import { Todo } from './models/todo';

@Component({
  selector: 'app-root',
  templateUrl: './app.component.html',
  styleUrl: './app.component.css'
})
export class AppComponent implements OnInit{
  title = 'day32-todo';

  taskList: Todo[] = []

  ngOnInit() {
    this.getTaskListFromLocalStorage();
    if (this.taskList.length > 0) {
      this.setRemoveTaskListTimeout();
    }
  }

  saveToTasklist(todos: Todo[]) {
    console.log(">>> adding to task column", todos)
    for (let index = 0; index < todos.length; index++) {
      this.taskList.push(todos[index])
    }
    console.log(">>>> current task list: " + this.taskList)
    this.saveTaskListToLocalStorage();
  }


  todoForEdit!: Todo;
  todoIndexToUpdate!: number;

  getTodoToEdit(todo: Todo) {
    this.todoForEdit = todo
    console.log(">>> todo to edit: " + JSON.stringify(todo))
  }

  updateTaskList(updatedTodo: Todo){
    console.log(">>>> updated data: " + JSON.stringify(updatedTodo))
    const indexForUpdate = updatedTodo.indexToUpdate as number
    this.taskList[indexForUpdate] = updatedTodo
    this.saveTaskListToLocalStorage();
  }


  // save tasklist into local storage
  saveTaskListToLocalStorage() {
    localStorage.setItem('taskList', JSON.stringify(this.taskList));
    this.setRemoveTaskListTimeout();
  }
  // get tasklist from local storage
  getTaskListFromLocalStorage() {
    const storedTaskList = localStorage.getItem('taskList');
    if (storedTaskList) {
      this.taskList = JSON.parse(storedTaskList);
    }
  }
  // set timeout 
  setRemoveTaskListTimeout() {
    setTimeout(() => {
      localStorage.removeItem('taskList');
      console.log('taskList removed from local storage');
    }, 5000);
  }

  
}
