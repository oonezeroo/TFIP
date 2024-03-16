package ibf2023.carthiddenform.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import ibf2023.carthiddenform.models.Item;

@Controller
@RequestMapping("/cart")
public class CartController {
    
    @GetMapping
    public ModelAndView getCartPage(){
        ModelAndView mav = new ModelAndView();
        mav.addObject("item", new Item());
        return mav;
    }

    @PostMapping
    public ModelAndView addItem(@RequestParam(defaultValue = "") String item, @RequestParam(defaultValue = "1") int quantity, @RequestParam(defaultValue = "") String _cart){
        ModelAndView mav = new ModelAndView("cart");
        Item newItem = new Item();

        newItem.setItem(item);
        newItem.setQuantity(quantity);

        
        mav.addObject("item", new Item());
        
        return mav;
    }

}
