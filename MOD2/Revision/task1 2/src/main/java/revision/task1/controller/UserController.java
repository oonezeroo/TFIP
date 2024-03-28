package revision.task1.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import org.springframework.web.bind.annotation.PostMapping;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

import revision.task1.model.User;
import revision.task1.service.DataService;

@Controller
@RequestMapping
public class UserController {

    @Autowired
    DataService dataService;

    @GetMapping
    public ModelAndView showForm() {
        ModelAndView mav = new ModelAndView("form");
        User user = new User();
        mav.addObject("user", user);
        return mav;
    }

    @PostMapping("/signin")
    public ModelAndView submitForm(@ModelAttribute("user") @Valid User user, BindingResult bindings, HttpSession sess) {
        ModelAndView mav = new ModelAndView();

        User validuser = (User) sess.getAttribute("login");

        mav.addObject("user", user);

        if (bindings.hasErrors()) {
        mav.setViewName("form");
        return mav;
        }

        sess.setAttribute("login", user);

        if (user.getGender().equalsIgnoreCase("m")) {
            sess.setAttribute("male", user.getGender());
        } else if (user.getGender().equalsIgnoreCase("f")){
            sess.setAttribute("female", user.getGender());
        } 

        
        mav.setViewName("redirect:/list");
        return mav;
    }


    @GetMapping("/signout")
    public ModelAndView signOut(HttpSession sess){
        ModelAndView mav = new ModelAndView();

        if (sess.getAttribute("login") == null) {
            mav.setViewName("redirect:/");
            return mav;
        }

        sess.invalidate();
        mav.setViewName("redirect:/");
        return mav;
    }

}
