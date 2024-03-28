package ibf2024.todo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping
public class LoginController {
    


    @GetMapping("/login")
    public String goLoginPage( Model model){
        return "login";
    }

    @PostMapping("/login/success")
    public String goLoginPage(@RequestParam MultiValueMap<String, String> queryParams,  Model model, HttpSession sess){

        sess.getAttribute("valid");

        
        String ageString = queryParams.getFirst("age");
        int age = Integer.parseInt(ageString);
        
        if (age < 11  ) {
            return "redirect:/refused.html";
        }
        
        sess.setAttribute("valid", age);
            return "redirect:/list";
       
    }

    @GetMapping("/signout")
    public String signOut(HttpSession sess){
        sess.invalidate();
        return "redirect:/login";
    }

}
