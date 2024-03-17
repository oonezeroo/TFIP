package com.example.day13.controllers;

import java.util.LinkedList;
import java.util.List;


import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Controller;
import org.springframework.util.MultiValueMap;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.example.day13.models.Item;
import com.fasterxml.jackson.annotation.JsonCreator.Mode;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import jakarta.validation.OverridesAttribute.List;

@Controller
@RequestMapping
public class CartController {

    @GetMapping(path = "/")
    public ModelAndView getIndex(HttpSession sess){
        ModelAndView mav = new ModelAndView("cart");
        mav.addObject("item", new Item());
        List<Item> cart = getCart(sess);
        return mav;
    }



    @PostMapping(path = "/cart2")
    public ModelAndView postCart2(@ModelAttribute @Valid Item item, BindingResult bingings) { // binging has to be
                                                                                              // immediate after item,
                                                                                              // has to be last param
        ModelAndView mav = new ModelAndView("cart"); // pass in param is similar to setview()
        
        // syntactic validation
        if (bingings.hasErrors()) {
            // System.out.println("has error");
            // if (bingings.hasFieldErrors()) {
            // System.out.printf(">> name has error");
            // System.err.println(bingings.getFieldError("name"));
            mav.addObject("item", item);
        } else if


            // Semantic validation
             ("apple".equals(item.getName())) {
                System.out.printf(">>> apple error: ");
                FieldError err = new FieldError("item", "name", "we dont sell apple here");
                // ObjectError err = new ObjectError("name", "we don't sell apple here"); // 1st param is field name
                bingings.addError(err);
                mav.addObject("item", item);


                ObjectError objErr = new ObjectError("globalError", "this err belongs to the form");
                bingings.addError(objErr);
            } else
            
            mav.addObject("item", item);
            cart.add(item);

        System.err.printf("This is cart2 item %s\n", item);
        return mav;
    }

    @PostMapping(path = "/cart2")
    public ModelAndView postCart(@RequestBody MultiValueMap<String, String> form,
            @RequestParam String name,
            @RequestParam int quantity,
            @RequestBody String payload) {
        ModelAndView mav = new ModelAndView("cart");

        if (quantity < 0) {
            mav.setStatus(HttpStatusCode.valueOf(400));
        }

        System.out.printf("this is the form %s\n", form);
        System.out.printf("this is the name %s\n", name);
        System.out.printf("this is the name %d\n", quantity);
        System.out.printf("this is the form %s\n", payload);

        return mav;
    }


    private List<Item> getCart(HttpSession sess){
        List<Item> cart = (List<Item>)sess.getAttribute("cart");
        // check if cart exits, if cart dont exist, then this is a new session
        // initialize the session
        if (null == cart) {
            cart = new LinkedList<>();
            sess.setAttribute("cart", cart);
        }
    }

}
