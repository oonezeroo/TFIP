import { Component, Input, Output } from '@angular/core';
import { Todo } from '../../models/todo';
import { Subject } from 'rxjs';

@Component({
  selector: 'app-tasklist',
  templateUrl: './tasklist.component.html',
  styleUrl: './tasklist.component.css'
})
export class TasklistComponent {
  

  @Input()
  todoList: Todo[] = []

  onDelete(index: number){
    this.todoList.splice(index, 1)
  }
 

  @Output()
  editTodo = new Subject<Todo>()


  onEdit(index: number){
    this.todoList[index].indexToUpdate = index;
    this.editTodo.next(this.todoList[index])
  }

}
