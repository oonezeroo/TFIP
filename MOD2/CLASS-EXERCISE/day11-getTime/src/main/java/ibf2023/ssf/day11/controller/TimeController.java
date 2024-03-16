package ibf2023.ssf.day11.controller;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

// this is class to generate the dynamic time page

// GET /time
@Controller
@RequestMapping(path = "/time")
public class TimeController {
    
    


    // main resource /time
    @GetMapping
    public String getTime(Model model){
        System.out.println(">>>>> GET /time");
        String currTime = (new Date()).toString();
        String email = "TESTING@gmail.com";
        model.addAttribute("time", currTime);
        model.addAttribute("email", email);
        return "time"; //return the html file name
    }


    // sub resource
    @GetMapping(path = {"/dayofweek", "/dow"}) // METHOD: GET   RESOURCE: time/dow or time/dayofweek
    public String getDayofWeek(Model model) {
        DateFormat formatter = new SimpleDateFormat("EEEE");
        Date date = new Date();
        String dayofweek = formatter.format(date);
        model.addAttribute("dow", dayofweek); // dow is the {txt} in html
        // put the data into the model as you can see on top
        return "dayofweek"; // name of the html file
    }



}
