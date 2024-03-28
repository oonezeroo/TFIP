package nus.edu.iss.practicetest.restcontroller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import nus.edu.iss.practicetest.model.Todo;
import nus.edu.iss.practicetest.service.TodoService;

@RestController
@RequestMapping("/api/todo")
public class TodoRestController {
    

    @Autowired
    TodoService todoService;

    @GetMapping("/list")
    public ResponseEntity<List<Todo>> getEntireList(){
        List<Todo> todoList = todoService.getEntireList();
        return ResponseEntity.ok().body(todoList);
    }

    @GetMapping("/list/filter")
    public ResponseEntity<List<Todo>> getListByStatus(String status){
        List<Todo> listByStatus = todoService.getListByStatus(status);
        return ResponseEntity.ok().body(listByStatus);
    }
    

    @PostMapping("/add/success")
    public ResponseEntity<String> addTodo(Todo todo){
        todoService.addTodo(todo.getId(), todo);
        return ResponseEntity.ok("Todo added successfully");
    }

    @DeleteMapping("/delete/success/{id}")
    public ResponseEntity<String> deleteTodo(@PathVariable("id") String id){
        todoService.deleteTodo(id);
        return ResponseEntity.ok("Todo deleted successfully");
    }

    @GetMapping("edit/{id}")
    public ResponseEntity<Todo> getOneTodo(@PathVariable("id") String id){
        Todo todo = todoService.getOneTodo(id);
        return ResponseEntity.ok().body(todo);
    }

    @PutMapping("/edit/{id}/success")
    public ResponseEntity<String> updateTodo(@PathVariable("id") String id, Todo todo){
        todoService.editTodo(id, todo);
        return ResponseEntity.ok("Todo updated successfully");
    }
   

}
