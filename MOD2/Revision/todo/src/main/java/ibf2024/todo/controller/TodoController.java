package ibf2024.todo.controller;

import java.text.ParseException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import ibf2024.todo.model.Todo;
import ibf2024.todo.restcontroller.TodoRestController;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
@RequestMapping
public class TodoController {

    @Autowired
    TodoRestController todoRestController;

    @GetMapping("/add")
    public String goAddPage(Model model, HttpSession sess) {
        if (sess.getAttribute("valid") == null) {
            return "redirect:/refused.html";
        }
        Todo todo = new Todo();
        model.addAttribute("todo", todo);
        return "add";
    }

    @PostMapping("/added")
    
    public String createTodo(@ModelAttribute("todo") @Valid Todo todo, BindingResult bindings, Model model, HttpSession sess) {
        if (sess.getAttribute("valid") == null) {
            return "redirect:/refused.html";
        }



        todoRestController.createTodo(todo);
        if (bindings.hasErrors()) {

            return "add"
;        }
        return "redirect:/list";
    }

    @GetMapping("/list")
    public String getAllList(Model model, HttpSession sess) throws ParseException {
        if (sess.getAttribute("valid") == null) {
            return "redirect:/refused.html";
        }
        List<Todo> listOfTodo = todoRestController.getAll().getBody();
        model.addAttribute("listoftodo", listOfTodo);
        return "listing";
    }

    @GetMapping("/list/filter")
    public String getListByStatus(@RequestParam String status, Model model, HttpSession sess) throws ParseException {
        if (sess.getAttribute("valid") == null) {
            return "redirect:/refused.html";
        }
        List<Todo> listByStatus = todoRestController.getByStatus(status).getBody();
        model.addAttribute("listoftodo", listByStatus);
        return "listing";
    }

    @DeleteMapping("/delete/{id}")
    public String deleteById(@PathVariable String id, Model model, HttpSession sess) throws ParseException{
        if (sess.getAttribute("valid") == null) {
            return "redirect:/refused.html";
        }
        todoRestController.deleteById(id);
        return "redirect:/list";
    }

    @GetMapping("/edit/{id}")
    public String goEditPage(@PathVariable String id, Model model, HttpSession sess) throws ParseException{
        if (sess.getAttribute("valid") == null) {
            return "redirect:/refused.html";
        }
        Todo todo = todoRestController.getById(id).getBody();
        model.addAttribute("updatetodo", todo);
        return "edit";
    }


    @PutMapping("/edit/{id}/success")
    public String updateById(@PathVariable String id, @ModelAttribute("updatetodo") @Valid Todo todo, BindingResult bindings, Model model, HttpSession sess) throws ParseException{
        if (sess.getAttribute("valid") == null) {
            return "redirect:/refused.html";
        }
        todoRestController.updateById(id, todo);
        return "redirect:/list";
    }

}
