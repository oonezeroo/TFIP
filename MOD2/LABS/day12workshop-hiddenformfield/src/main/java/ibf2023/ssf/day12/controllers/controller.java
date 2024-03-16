package ibf2023.ssf.day12.controllers;

import java.util.ArrayList;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
@RequestMapping(path = {"/", "/index.html"})
public class controller {
    
    List<String> cart= new ArrayList<>();

    @GetMapping(path="/add")
    public String addItem(
        @RequestParam(name="item" ) String item,
        @RequestParam(name="quantity") String quantity,
        @RequestParam(name="cart") List<String> cart 
    ){
        System.out.printf("item added %s\n", item);
        
        // add the item into cart
        System.out.println("emptycart: " + cart.toString());
        String itemQuantity = item.concat("|").concat(quantity);
        cart.add(itemQuantity);
        System.out.println(cart.toString());
        return "index";
    }
}
