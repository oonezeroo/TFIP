package ibf2023.day14lecture.controller;

import org.springframework.stereotype.Controller;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;


import org.springframework.ui.Model;
import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping(path="/home")
public class HomeController {

   @GetMapping(path="/pagea")
    public String pageA(Model model, HttpSession httpSession){
        //goto pagea.html
        return "pagea";
    }

    @PostMapping(path="/pagea")
    public String postPageA(@RequestBody MultiValueMap<String, String> form, HttpSession httpSession, Model model){
        String fullname = form.getFirst("fullname"); // fullname is same as name="fullname" in pagea html file
        
        httpSession.setAttribute("fullname", fullname);

        model.addAttribute("fullname", httpSession.getAttribute("fullname").toString());
        // get pageb html
        return "pageb";
    }

    @GetMapping(path ="/pagec")
    public String navigatepageC(org.springframework.ui.Model model, HttpSession httpSession){
        String fullname = httpSession.getAttribute("fullname").toString(); // get attr is returning ob so need to string
        model.addAttribute("fullname", fullname);
        return "pagec";
    }

    @GetMapping(path="page0")
    public String redirectBackPageA(HttpSession httpSession ){
        httpSession.invalidate();
        return "redirect:/home/pagea";
    }

}
