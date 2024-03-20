package nus.edu.iss.practicetest.restcontroller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpSession;
import nus.edu.iss.practicetest.model.Login;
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
        for (Todo todo : todoList) {
            System.err.println("Resssstttttt: " + todo.getName());
        }
        return ResponseEntity.ok().body(todoList);
    }
    

    @PostMapping("/add/success")
    public ResponseEntity<String> addTodo(Todo todo){
        todoService.addTodo(todo.getId(), todo);
        return ResponseEntity.ok("Todo added successfully");
    }

    @GetMapping("/login")
    public String goLoginPage(@ModelAttribute("login") Login newLogin, Model model){
        model.addAttribute("newLogin", new Login());
        return "login";
    }

}
