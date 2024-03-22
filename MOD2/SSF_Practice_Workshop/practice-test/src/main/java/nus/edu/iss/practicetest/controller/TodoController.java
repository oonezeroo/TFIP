package nus.edu.iss.practicetest.controller;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.MultiValueMap;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import nus.edu.iss.practicetest.model.Login;
import nus.edu.iss.practicetest.model.Todo;
import nus.edu.iss.practicetest.restcontroller.TodoRestController;

@Controller
@RequestMapping("/todo")
public class TodoController {
    
    @Autowired
    TodoRestController todoRestController;

    @GetMapping("/list")
    public String showEntireList(Model model, HttpSession sess){
        List<Todo> todoList = todoRestController.getEntireList().getBody();
        model.addAttribute("todolist", todoList);
        sess.getAttribute("fullname");
        List<String> filters = Arrays.asList("Pending", "Started", "Progress", "Completed");
        model.addAttribute("filter", filters);
        sess.getAttribute("age");
        return "listing";
    }

    @GetMapping("/add")
    public String getAddPage(Model model){
        Todo todo = new Todo();
        model.addAttribute("newtodo", todo);
        return "add";
    }


    @PostMapping("/add/success")
    public String addTodo( @ModelAttribute(value = "newtodo") @Valid Todo newtodo, BindingResult bindings, Model model){
        if (bindings.hasErrors()){
            for (FieldError error : bindings.getFieldErrors()) {
            System.out.println("Field: " + error.getField() + ", Error: " + error.getDefaultMessage());
        }
            return "add";
        } else if (newtodo.getId().toString().length() > 50) {
            System.out.println("UUID is longer than 50 char");
            ObjectError objectError = new ObjectError("globalError", "This error belongs to the entire page");
            bindings.addError(objectError);
        }
        todoRestController.addTodo(newtodo);
        model.addAttribute("savedtodo", newtodo);
        return "redirect:/todo/list";
    }



    @GetMapping("/login")
    public String goLoginPage(@ModelAttribute("login") Login newLogin, Model model){
        model.addAttribute("newLogin", new Login());
        return "login";
    }

    @PostMapping("/login/success")
    public String loginSuccessfully(@ModelAttribute("login") Login loginForm, HttpSession sess, Model model){
        if (loginForm != null) {
            sess.setAttribute("fullname", loginForm.getLogin_name());
            sess.setAttribute("age", loginForm.getAge());
        }
        
        return "redirect:/todo/list";
    }
}
