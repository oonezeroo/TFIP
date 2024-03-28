package sg.edu.nus.iss.ibfb4ssfassessment.controller;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.Period;
import java.time.ZoneId;

import java.util.Date;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import sg.edu.nus.iss.ibfb4ssfassessment.model.Login;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping
public class LoginController {

    // // TODO: Task 6
    @GetMapping
    public String login(Model model, HttpSession session) {

        if (session.getAttribute("validlogin") != null) {
            System.out.println("user need to log out to access login page");
            return "redirect:/movie/list";
        }

        Login login = new Login();
        model.addAttribute("login", login);
        return "view0";
    }

    // // TODO: Task 7
    @PostMapping("/login/success")
    public String processlogin(@ModelAttribute("login") @Valid Login login, BindingResult bindings, Model model,
            HttpSession session) {

        if (session.getAttribute("validlogin") != null) {
            System.out.println("user need to log out to access login page");
            return "redirect:/movie/list";
        }
         SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
        Date today = new Date();
        Date birthDate = login.getBirthDate();
        
        
        if (bindings.hasErrors()) {
            model.addAttribute("login", login);
            return "view0";
        } else if (sdf.format(birthDate).toString().equals(sdf.format(today).toString())){
             FieldError err = new FieldError("login", "birthDate", "Cannot be today's date");
                
                bindings.addError(err);
                model.addAttribute("login", login);
                return "view0";
        }



        session.setAttribute("validlogin", session);

        int age = validateAge(login.getBirthDate());

        if (age < 13) {
            System.out.println("\nage: " + age);
            session.setAttribute("under13", age);
            System.out.println("under13 is not null");
        } else if (age < 18) {
            System.out.println("\nage: " + age);
            session.setAttribute("under18", age);
            System.out.println("under 13 is null");
            System.out.println("under 18 is not null");
        }

        System.out.println("\nage: " + age);

       

        System.out.println("\n\n " + login.toString() + " login info \n\n");
        return "redirect:/view1.html";
    }

    public int validateAge(Date dob) {
        LocalDate now = LocalDate.now();
        Period period = Period.between(dob.toInstant().atZone(ZoneId.systemDefault()).toLocalDate(), now);
        int age = period.getYears();
        return age;
    }

    // // For the logout button shown on View 2
    // // On logout, session should be cleared
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }

}
