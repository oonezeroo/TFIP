package revision.productlist;

import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import jakarta.validation.Valid;

@Controller
@RequestMapping
public class UserController {


    @GetMapping
    public String showLoginPage(Model model){
        
        User user = new User();
        model.addAttribute("user", user);
        return "form";
    }

    // @PostMapping("/login")
    // public String showLoginPage(@ModelAttribute("user") @Valid User user, BindingResult bindings, Model model){
    //     model.addAttribute("login", user);
    //     return "form";
    // }
    
}
