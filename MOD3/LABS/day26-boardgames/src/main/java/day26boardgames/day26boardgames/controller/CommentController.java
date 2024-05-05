package day26boardgames.day26boardgames.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;


import day26boardgames.day26boardgames.model.Comments;
import day26boardgames.day26boardgames.restcontroller.CommentRestcontroller;
import jakarta.validation.Valid;

@Controller
@RequestMapping
public class CommentController {
    
    @Autowired
    private CommentRestcontroller restcontroller;
    
    @GetMapping(path="/review")
    public String showReviewform(Model model){
        Comments comments = new Comments();
        model.addAttribute("comments", comments);
        return "review";
    }

    @PostMapping(path = "/create", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    public String createNewReview(@ModelAttribute("comments") @Valid Comments comments, BindingResult binding, Model model){
        if (binding.hasErrors()) {
            model.addAttribute("comments", comments);
            return "review";
        }
        restcontroller.createNewReview(comments);
        return "redirect:/success.html";
    }
}
