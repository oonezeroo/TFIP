package main.java.vttp2023.ssf.day19.day19.controller;

import java.security.SecureRandom;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute; 
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import vttp2023.ssf.day19.day19.Service.LoginService;
import vttp2023.ssf.day19.day19.model.Attempt;
import vttp2023.ssf.day19.day19.model.Login;

@Controller
@RequestMapping(path = { "/", "/index.html" })
public class LoginController {

    @Autowired
    LoginService loginService;

    @GetMapping
    public ModelAndView getIndex(HttpSession sess) {
        ModelAndView mav = new ModelAndView("index");
        mav.addObject("login", new Login());
        
        return mav;
    }

    @PostMapping(path = "/login")
    public ModelAndView login(@ModelAttribute @Valid Login login, BindingResult bindings, HttpSession sess) {
        ModelAndView mav = new ModelAndView("index");
        String name = login.getName();
        String password = login.getPassword();
        Attempt attempt = getSession(sess);
        System.out.println(attempt.getAttempt() + " ::: 2nd time attempt count");
        int attemptCount = attempt.getAttempt() + 1;
        System.out.println("aatcount: " + attemptCount);
        mav.addObject("attempcount", attemptCount);

        if (name.equals("fred") && password.equals("123")) {
            mav.setViewName("redirect:/success.html");
            System.out.println("login success");
            
        } else {
            attempt.setAttempt(attemptCount);
            int randomOp1 = generateRanNum1();
            int randomOp2 = generateRanNum2();
            int operand1 = attempt.setOperand1(randomOp1);
            int operand2 = attempt.setOperand1(randomOp2);
            
            mav.addObject("captcha", attemptCount);
            mav.addObject("operand1", operand1);
            mav.addObject("operand2", operand2);

            ObjectError objErr = new ObjectError("globalError",
                    "Your account will be suspended if you exceed 3 login attempts");

            bindings.addError(objErr);

            if (attemptCount > 3) {

                mav.setViewName("redirect:/suspended.html");
                sess.invalidate();
                return mav;
            }

        }

        return mav;
    }

    public Attempt getSession(HttpSession sess) {
        Attempt attempt = (Attempt) sess.getAttribute("attempt");
        if (attempt == null) {
            attempt = new Attempt();
            sess.setAttribute("attempt", attempt);
        }
        return attempt;
    }

    public int generateRanNum1(){
        Random random = new SecureRandom();
        int operand = random.nextInt(1, 11);
        return operand;
    }

    public int generateRanNum2(){
        Random random = new SecureRandom();
        int operand = random.nextInt(1, 11);
        return operand;
    }


    @PostMapping("/logout")
    public ModelAndView logout(HttpSession sess){
        sess.getAttribute("attempt");
        sess.invalidate();
        ModelAndView mav = new ModelAndView("redirect:/");
        mav.addObject("login", new Login());        
        return mav;
        
    }

}
