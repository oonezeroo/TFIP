package day23.workshop.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import day23.workshop.model.Bgg;
import day23.workshop.service.BggService;

@Controller
@RequestMapping
public class BggController {
    @Autowired
    BggService service;


    
    @GetMapping("/list")
    public ModelAndView getGamesByName(@RequestParam("search") String search){
        ModelAndView mav = new ModelAndView();
        System.out.println("search" + search);
        List<Bgg> result = service.findByName(search);
        mav.addObject("result", result);
        mav.setViewName("list");
        return mav; 
    }
}
