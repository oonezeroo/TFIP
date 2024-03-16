package com.example.demo.controllers;

import java.security.SecureRandom;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;
import java.util.Set;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import com.example.demo.models.Quickpick;

@Controller
@RequestMapping
public class NumberController {
    

    @GetMapping(path={"/", "index.html"})
    public ModelAndView getIndex(){
        ModelAndView mav = new ModelAndView("quickpick");
        Quickpick quickpick = new Quickpick();
        mav.addObject("quickpick", quickpick);
        return mav;
    }


    @PostMapping(path={"/quickpick"})
    public ModelAndView generateNum(@ModelAttribute Quickpick quickpick){
        ModelAndView mav = new ModelAndView("sets");
        int startNum = quickpick.getStartNum();
        int endNum = quickpick.getEndNum();
        int count = quickpick.getCount();

        List<Quickpick> listOfNum = new LinkedList<>();
        for (int i = 0; i < count; i++) {
            listOfNum.add(new Quickpick(startNum, endNum, i+1));
        }
        System.out.println(listOfNum);
        mav.addObject("listofnum", listOfNum);
        
        Random rand = new SecureRandom();
        Set<Integer> randomNumbers = new HashSet<>();
       
        
            while (randomNumbers.size() < 6) {
                randomNumbers.add(rand.nextInt(startNum, endNum));
            }
          
            mav.addObject("randomnumbers", randomNumbers);
        

        
        mav.addObject("quickpick", quickpick);
        return mav;
    }



}
