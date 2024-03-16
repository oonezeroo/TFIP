package ibf2023.ssf.day12.workshop.controller;

import java.security.SecureRandom;
import java.util.Random;
import org.springframework.ui.Model;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;



@Controller
@RequestMapping(path = { "/", "/index.html" })
public class NumberController {

    // NEVER EVER declare global var here, not thread safe
    // e.g. Random random = new Random(); int number;
    // only @Autowired are threadsafe

    @GetMapping
    public String getIndex(Model model) {

        // Random random = new Random();
        Random rand = new SecureRandom();

        int number = rand.nextInt(31);

        // String src = "/numbers/number" + number + ".jpg";
        String imageurl = "/images/number%d.jpg".formatted(number);

        model.addAttribute("imageurl", imageurl);

        // whatever you return refers to template directory
        return "index";
    }

}
