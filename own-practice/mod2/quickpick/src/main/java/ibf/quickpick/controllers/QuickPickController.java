package ibf.quickpick.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping
public class QuickPickController {

    @GetMapping(path = { "/", "/index.html" })
    public ModelAndView getIndex() {
        ModelAndView mav = new ModelAndView("index");
        return mav;
    }

    @PostMapping(path = "/submit")
    public ModelAndView getNumbers(@RequestParam MultiValueMap<String, String> numbers) {
        ModelAndView mav = new ModelAndView("result");
        System.out.println(numbers);
        String county = numbers.getFirst("count");

        mav.addObject("county", county);
        return mav;
    }

}
