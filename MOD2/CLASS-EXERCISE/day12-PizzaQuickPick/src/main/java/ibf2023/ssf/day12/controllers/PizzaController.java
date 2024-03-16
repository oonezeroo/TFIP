package ibf2023.ssf.day12.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping(path = "/pizza")
public class PizzaController {

    @GetMapping
    public String getPizza(
            @RequestParam MultiValueMap<String, String> orderForm) { // get all the values from a form

                System.out.println("===================================\n");
        for (String ctrlName : orderForm.keySet()) { // loop through all collected data in a MAP
            System.out.printf("key: %s, values: %s \n", ctrlName, orderForm.get(ctrlName));
        }

        return "redirect:/";
    }
}
