import { Component, Input, OnInit, Output, SimpleChanges } from '@angular/core';
import { FormArray, FormBuilder, FormControl, FormGroup, Validators } from '@angular/forms';
import { Todo } from '../../models/todo';
import { Subject } from 'rxjs';
import { cannotBePast } from '../../custom_validation';


@Component({
  selector: 'app-todo',
  templateUrl: './todo.component.html',
  styleUrl: './todo.component.css'
})
export class TodoComponent implements OnInit{

  todoForm!: FormGroup; // final group of form data submitted
  todoArray!: FormArray; // array of todos inserted
  
  
  // fb dependency injection
  constructor(private formBuilder: FormBuilder) {  }

  todo: Todo = new Todo('', '', null, false)

  
  ngOnInit(): void {
    this.todoArray = this.formBuilder.array([])

    this.todoForm = this.formBuilder.group({
      todos: this.todoArray
    })
  }

 
  insertMoreTodo(): void {
    const singleTodo = this.formBuilder.group({
      description: this.formBuilder.control<string>('', [Validators.required, Validators.minLength(3)]),
      priority: this.formBuilder.control<string>('low', [Validators.required]),
      due: this.formBuilder.control<Date | null>(null, [Validators.required, cannotBePast]),
      indexToUpdate: this.formBuilder.control<number | null>(null)
    });
    this.todoArray.push(singleTodo); // Fixed variable name
  }

  @Output()
  saveToTasklist = new Subject<Todo[]>()

  processTodoForm(){
    const todoList = this.todoForm.value;
    console.log(">>> length of todo array: " + todoList.todos.length)
    
    const taskList: Todo[] = []
    
   for (var todo of todoList.todos) {
    console.log(">>>>> todo added " + JSON.stringify(todo))
    let newTodo = new Todo(todo.description, todo.priority, todo.due, false)
    taskList.push(newTodo)
  }
  console.log(">>>> whole array " + JSON.stringify(todoList.todos))

  this.saveToTasklist.next(taskList)
  }


  @Input()
  todoToEdit!: Todo;

  editMode: Boolean = false;

  editFormGroup!: FormGroup;

  ngOnChanges(changes: SimpleChanges) {
    if (changes['todoToEdit'] && changes['todoToEdit'].currentValue) {
      const todo = changes['todoToEdit'].currentValue;
      this.editFormGroup = this.todoArray.at(0) as FormGroup;
      this.editFormGroup.patchValue(todo); 
      this.editMode = true;
      console.log("ngOnChanges detected and form updated:", this.editFormGroup.value);
    }
  }

  cancelEdit() {
    this.editMode = false;
    this.todoForm.reset();
  }

  @Output()
  updatedTodo = new Subject<Todo>()

  updateEditedTodo() {
    const todo = this.editFormGroup.value;
    this.updatedTodo.next(todo)
    this.editMode = false;
    this.todoForm.reset();
  }


}
