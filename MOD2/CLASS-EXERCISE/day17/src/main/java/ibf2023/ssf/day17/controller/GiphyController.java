package ibf2023.ssf.day17.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import ibf2023.ssf.day17.model.GiphyImage;
import ibf2023.ssf.day17.service.GiphyService;

@Controller
@RequestMapping
public class GiphyController {

    @Autowired
    GiphyService giphyService;
    
    // @GetMapping
    // public String goSearchPage(Model model){
    //    GiphyImage gImage = new GiphyImage(null, null);
    //    model.addAttribute("giphy", gImage);
    //     return "search";
    // }



    @GetMapping("/search")
    public ModelAndView getImageList(@RequestParam String q){
        List<GiphyImage> result = giphyService.search(q);
        ModelAndView mav = new ModelAndView("result");
        mav.setStatus(HttpStatusCode.valueOf(200));
        mav.addObject("q", q);
        mav.addObject("gifs", result);
        return mav;
    }
    
    

}
