package ibf2023.ssf.day12.controllers;

import java.security.SecureRandom;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;

import javax.print.attribute.standard.Media;

import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import ibf2023.ssf.day12.models.QuickPick;

@Controller
@RequestMapping(path = "/rnd", produces = MediaType.TEXT_HTML_VALUE) // optional put a path here
                                                                     // mediatype isvtelling that it's going to be HTML we hav                                                      // multiple GET getting different type of data
public class RandomNumberController {

    // <a href="/rnd/1?startNum=1&endNum=10">ABC</a>

    @GetMapping(path="/picks")
    public ModelAndView getPicks(
    @RequestParam(defaultValue = "10") int pickCount){ // the form on homepage default set to 10
    

    List<QuickPick> picks = new LinkedList<>();

    for (int i = 0; i < pickCount; i++) { // loop through the pickCount 
    picks.add(new QuickPick(-100, 100, i + 1)); //to add rand num data into list
    } 
    
    ModelAndView mav = new ModelAndView(); 
    mav.setViewName("quick_picks"); // display in quick_picks html file
    mav.addObject("picks", picks); // obj list of rand nums, later add to html for display
    mav.setStatus(HttpStatusCode.valueOf(200));

    return mav;
    }

    // GET/rnd/{count}
    @GetMapping(path = "{count}") // use path to take in param... localhost8080/rnd/5
    public ModelAndView getRandom(
    @PathVariable int count,
    @RequestParam(defaultValue = "1") int startNum,
    @RequestParam(defaultValue = "100") int endNum
    ){
    System.out.printf(">>> count: %d, startNum: %d, endNum: %d\n", count, startNum, endNum);
    return getRandomList( startNum, endNum, count);
    }


    // GET /rnd/list
    @GetMapping(path = "/list")
    public ModelAndView getRandomList(
            @RequestParam(defaultValue = "1") int startNum,
            @RequestParam(defaultValue = "100") int endNum,
            @RequestParam(required = true) int count
            // ,@RequestParam MultiValueMap<String, String> queryParams
            ) 
            {
        

        // int startNum = Integer.parseInt(queryParams.getFirst("startNum"));
        // int endNum = Integer.parseInt(queryParams.getFirst("endNum"));
        ModelAndView mav = new ModelAndView();     
        
        if (startNum > endNum) { // is the 1 is bigger than 100
            mav.setViewName("error"); // go to error html page
            mav.addObject("message", "Start number %d is bigger than end number %d".formatted(startNum, endNum));
            mav.setStatus(HttpStatusCode.valueOf(400));
            return mav;
        }

        Random rand = new SecureRandom();
            List<Integer> nums = new LinkedList<>();
            for (int i = 0; i < count; i++) {
                nums.add(rand.nextInt(startNum, endNum + 1)); // +1 becuz i < count(100)
            }

        mav.setViewName("numlist"); // view in this html file name
        mav.addObject("randNums", nums); 
        mav.setStatus(HttpStatusCode.valueOf(200));

        return mav;
    }

    // GET /rnd
    // Accept: text/html
    @GetMapping(produces = MediaType.TEXT_HTML_VALUE)
    // @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE) // can tell this to
    // get any mediatype of content
    public String getRandom(Model model) {
        // create number generator
        Random rand = new SecureRandom();
        int value = rand.nextInt(1, 11);
        boolean odd = (value % 2) > 0;
        model.addAttribute("rndNum", value);

        model.addAttribute("odd", odd);

        // templates/numbers.html
        return "numbers";
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseBody
    // usually accept only takes 1 types
    // text/html,application/xhtml+xml,application/xml;q=0.9,image/avif,image/webp,image/apng,*/*;q=0.8,application/signed-exchange;v=b3;q=0.7
    public ResponseEntity<String> getMethodName() {
        return ResponseEntity.ok("{\"rnd\": 45}");
    }
}
