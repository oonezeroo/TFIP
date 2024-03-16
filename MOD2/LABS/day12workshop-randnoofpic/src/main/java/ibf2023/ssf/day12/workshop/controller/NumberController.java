package ibf2023.ssf.day12.workshop.controller;

import java.security.SecureRandom;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping(path = { "/", "/index.html" })
public class NumberController {

    @GetMapping(path = "/submit")
    public String getInput(@RequestParam(name = "input", defaultValue = "10") int number, Model model) {
        System.out.println("Inside getInput method");
        System.out.println("got number: " + number);

        Random rand = new SecureRandom();
        Set<String> urlList = new HashSet(); // make sure is unique cards in set
        while (urlList.size() < number) { // fill up x size set with unique cards
            urlList.add("/images/number" + rand.nextInt(1, 30 + 1) + ".jpg");
        }
        System.out.println(urlList);

        model.addAttribute("number", number);
        model.addAttribute("urllist", urlList);
        return "result";
    }

}
