package day29.day29;

import java.util.logging.Logger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.filter.CommonsRequestLoggingFilter;


@Controller
@RequestMapping
public class IndexController {


    private Logger loggers = Logger.getLogger(IndexController.class.getName());
    
    @Autowired
    private CommonsRequestLoggingFilter logger;

    @GetMapping("/")
    public String getMethodName(@RequestParam String param) {
        loggers.info(">>>> log from index");
        loggers.warning(">>>>warning");
        return "index";
    }
    
}
