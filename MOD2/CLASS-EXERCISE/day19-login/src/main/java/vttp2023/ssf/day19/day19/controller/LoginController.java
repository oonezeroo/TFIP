package vttp2023.ssf.day19.day19.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import jakarta.validation.Valid;
import vttp2023.ssf.day19.day19.Service.LoginService;
import vttp2023.ssf.day19.day19.model.Login;

@Controller
@RequestMapping(path = { "/", "/index.html" })
public class LoginController {

    @Autowired
    LoginService loginService;

    @GetMapping
    public ModelAndView getIndex() {
        ModelAndView mav = new ModelAndView("index");
        mav.addObject("login", new Login());
        return mav;
    }

    // @GetMapping("/success")
    // public ModelAndView spage(){
    //     ModelAndView mav = new ModelAndView("success");
    //     return mav;
    // }


    @PostMapping(path = "/login")
    public ModelAndView login(@ModelAttribute @Valid Login login, BindingResult bindings) {
        ModelAndView mav = new ModelAndView();
        String name = login.getName();
        String password = login.getPassword();
        int failAttempt = 0;

        

        if (name.equals("fred") && password.equals("123")) {
            mav.setViewName("redirect:/success.html");
            System.err.println(name);
            System.err.println(password);
        } else {
            ObjectError objErr = new ObjectError("globalError", "You have 1 more attempt");
            bindings.addError(objErr);
            failAttempt++;
            mav.setViewName("index");
        }
        return mav;
    }

}
