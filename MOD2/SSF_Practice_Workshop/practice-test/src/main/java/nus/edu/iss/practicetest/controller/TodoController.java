package nus.edu.iss.practicetest.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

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
    public String showEntireList(Model model, HttpSession sess) {
        if (sess.getAttribute("login") == null) {
            return "redirect:/refused.html";
        }
        List<Todo> todoList = todoRestController.getEntireList().getBody();
        model.addAttribute("todolist", todoList);
        return "listing";
    }

    @GetMapping("/list/filter")
    public String showFilteredList(@RequestParam String status, Model model, HttpSession sess) {
        if (sess.getAttribute("login") == null) {
            return "redirect:/refused.html";
        }

        List<Todo> listByStatus = todoRestController.getListByStatus(status).getBody();
        model.addAttribute("todolist", listByStatus);
        return "listing";
    }

    @GetMapping("/add")
    public String getAddPage(Model model, HttpSession sess) {
        if (sess.getAttribute("login") == null) {
            return "redirect:/refused.html";
        }
        Todo todo = new Todo();
        model.addAttribute("newtodo", todo);
        return "add";
    }

    @PostMapping("/add/success")
    public String addTodo(@ModelAttribute(value = "newtodo") @Valid Todo newtodo, BindingResult bindings, Model model,
            HttpSession sess) {
        if (sess.getAttribute("login") == null) {
            return "redirect:/refused.html";
        }
        if (bindings.hasErrors()) {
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

    @DeleteMapping("/delete/success/{id}")
    public String deleteTodo(@PathVariable("id") String id, Model model, HttpSession sess) {
        if (sess.getAttribute("login") == null) {
            return "redirect:/refused.html";
        }
        System.err.println("idddd:::  " + id);
        todoRestController.deleteTodo(id);
        return "redirect:/todo/list";
    }

    @GetMapping("/edit/{id}")
    public String goUpdatePage(@PathVariable("id") String id, Model model, HttpSession sess) {
        if (sess.getAttribute("login") == null) {
            return "redirect:/refused.html";
        }
        Todo todo = todoRestController.getOneTodo(id).getBody();
        model.addAttribute("updatetodo", todo);
        return "edit";
    }

    @PutMapping("/edit/{id}/success")
    public String udpateTodo(@PathVariable("id") String id, @ModelAttribute("updatetodo") Todo todo, Model model,
            HttpSession sess) {
        if (sess.getAttribute("login") == null) {
            return "redirect:/refused.html";
        }
        todoRestController.updateTodo(id, todo);
        return "redirect:/todo/list";
    }

    @GetMapping("/login")
    public String goLoginPage(@ModelAttribute("login") Login newLogin, Model model) {
        model.addAttribute("login", new Login());
        return "login";
    }

    @PostMapping("/login/success")
    public String loginSuccessfully(@ModelAttribute("login") @Valid Login loginForm, BindingResult bindings,
            HttpSession sess, Model model) {
        Login login = (Login) sess.getAttribute("login");

        if (bindings.hasErrors()) {
            return "login";
        }

        if (loginForm.getAge() > 10) {
            sess.setAttribute("login", loginForm);
            return "redirect:/todo/list";
        }

        return "redirect:/underage.html";

    }

    @PostMapping("/logout/success")
    public String logout(HttpSession sess) {
        sess.invalidate();
        return "redirect:/todo/login";
    }
}
