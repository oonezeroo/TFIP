package day26.day26books.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import day26.day26books.model.Books;
import day26.day26books.service.LibraryService;

@Controller
@RequestMapping
public class LibraryController {
    
@Autowired
private LibraryService service;

    @GetMapping("/list")
    public ModelAndView searchBookByTitle(@RequestParam("q") String q){
        ModelAndView mav = new ModelAndView();
        List<Books> books = service.getAllBooksByTitle(q);
        mav.addObject("books", books);
        mav.setViewName("list");
        return mav;
    }


    @GetMapping("/book/{id}")
    public ModelAndView showBookByTitle(@PathVariable String id){
        ModelAndView mav = new ModelAndView();
        List<Books> book = service.showBookDetails(id);
        for (Books b : book) {
            System.out.println("titilelll: " + b.getTitle());
        }
        mav.addObject("book", book);
        mav.setViewName("bookdetails");
        return mav;
    }
}
