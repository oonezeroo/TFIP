package sg.edu.nus.iss.ibfb4ssfassessment.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.servlet.http.HttpSession;
import sg.edu.nus.iss.ibfb4ssfassessment.model.Movie;
import sg.edu.nus.iss.ibfb4ssfassessment.service.DatabaseService;


@Controller
@RequestMapping
public class MovieController {

    @Autowired
    DatabaseService databaseService;

    // // TODO: Task 8
    @GetMapping("movie/list")
    public String displayMovies(Model model, HttpSession session) {

        if (session.getAttribute("validlogin") == null ) {
            return "redirect:/";
        }

        List<Movie> movielist = databaseService.getAllMovies();
        model.addAttribute("movielist", movielist);
        return "view2";
    }

    // // TODO: Task 9
    @PutMapping("movie/list/{movieid}/{rated}")
    public String bookMovie(@PathVariable String movieid, @PathVariable String rated, Model model, HttpSession session)  {

        if (session.getAttribute("validlogin") == null ) {
            return "redirect:/";
        }

        
        if (session.getAttribute("under13") != null) {
            return "redirect:/view3.html";
        } else if (session.getAttribute("under18") != null && !rated.equals("PG-13")){
            return "redirect:/view3.html";
        } 

        databaseService.buyMovieById(movieid);  
        
        Movie movie = databaseService.getMovieById(Integer.valueOf(movieid));
        
        model.addAttribute("movietitle", movie.getTitle());
        
        return "view4";
    }

  
}
