package revision.task1.controller;

import java.util.LinkedList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import jakarta.servlet.http.HttpSession;
import revision.task1.model.Products;
import revision.task1.service.DataService;

@Controller
@RequestMapping
public class ProductController {



     @Autowired
    DataService dataService;





    @GetMapping("/list")
    public ModelAndView getAllProduct(HttpSession sess){
        
        ModelAndView mav = new ModelAndView("list");

        if (sess.getAttribute("login") == null) {
            mav.setViewName("redirect:/");
            return mav;
        }

        String gender = "";
        List<Products> allProducts = new LinkedList<>();
        if (sess.getAttribute("male") != null) {
            gender = "m";
            allProducts = dataService.getByGenderProducts(gender);
        } else if (sess.getAttribute("female") != null){
            gender = "f";
            allProducts = dataService.getByGenderProducts(gender);
        } else {
            allProducts = dataService.getAll();
        }

        mav.addObject("allproducts", allProducts);
        return mav;
    }





    @GetMapping("/list/{id}")
    public ModelAndView getById(@PathVariable String id, HttpSession sess){
        ModelAndView mav = new ModelAndView("oneproduct");

        if (sess.getAttribute("login") == null) {
            mav.setViewName("redirect:/");
            return mav;
        }

        Products productById = dataService.getById(id);
        mav.addObject("productbyid", productById);
        return mav;
    }






    @DeleteMapping("/list/{id}/deleted")
    public ModelAndView deleteById(@PathVariable String id, HttpSession sess){
        ModelAndView mav = new ModelAndView();

        if (sess.getAttribute("login") == null) {
            mav.setViewName("redirect:/");
            return mav;
        }

        dataService.deleteById(id);

        mav.setViewName("redirect:/list");
        return mav;
    }





    @PutMapping("/list/{id}/buy")
    public ModelAndView buyById(@PathVariable String id, HttpSession sess){
        ModelAndView mav = new ModelAndView();

        if (sess.getAttribute("login") == null) {
            mav.setViewName("redirect:/");
            return mav;
        }
        
        dataService.buyById(id);
        
        mav.setViewName("redirect:/list");
        return mav;
    }
}
