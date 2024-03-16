package ibf2023.ssf.day13.controllers;

import java.util.LinkedList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import ibf2023.ssf.day13.models.Todo;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
@RequestMapping
public class TodoController {
    
    @GetMapping(path = { "/", "/index.html" })
    public ModelAndView getIndex(HttpSession sess){
        ModelAndView mav = new ModelAndView("todo");
        mav.addObject("todo", new Todo()); //map the field to model
        mav.addObject("todoList", createTodoList(sess)); //create the todo list with session
        return mav;
    }


    @PostMapping(path="/todo")
    public ModelAndView addTodo(HttpSession sess, @ModelAttribute @Valid Todo todo, BindingResult bindings){

        ModelAndView mav = new ModelAndView("todo");

        List<Todo> todoList = createTodoList(sess);

        if (bindings.hasErrors()) {
            mav.addObject("todo", todo);
            System.out.println("err " + todo);
        }else{
            todoList.add(todo);
            System.out.println("todolist" + todoList);
            mav.addObject("todo", new Todo()); // processing the todo form operates on a fresh instance, avoiding any unintended side effects such as reusing stale data from previous requests
            mav.setViewName("redirect:/");
        }
        return mav;
    }


    private List<Todo> createTodoList(HttpSession sess){
        List<Todo> todoList = (List<Todo>)sess.getAttribute("todoList"); // http session always return an object, so we need to cast to the obj to the type we know it is
        if (todoList == null){
            todoList = new LinkedList<>();
            sess.setAttribute("todoList", todoList);
        }
        return todoList;
    }

    @PostMapping(path="/close")
    public String checkout(HttpSession sess){
        List<Todo> cart = createTodoList(sess);

        sess.invalidate();

        return "thankyou";

    }

}
