package day26boardgames.day26boardgames.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import day26boardgames.day26boardgames.model.Game;
import day26boardgames.day26boardgames.restcontroller.GameRestcontroller;

@Controller
@RequestMapping
public class GameController {
    
    @Autowired
    private GameRestcontroller restcontroller;

    @GetMapping(path="/searchname", produces = MediaType.APPLICATION_PROBLEM_JSON_VALUE)
    public String getGameByName(@RequestParam String name, @RequestParam Integer limit, @RequestParam Integer offset, Model model){
        model.addAttribute("result", restcontroller.getGamesByName(name, limit, offset).getBody());
        return "game";
    }

    @GetMapping("/searchrank")
    public String getGameByRank(@RequestParam Integer ranking, @RequestParam Integer limit, @RequestParam Integer offset, Model model) {
        model.addAttribute("result", restcontroller.getGamesByRank(ranking, limit, offset).getBody());
        return "game";
    }

    @GetMapping("/searchid")
    public String findGameById(@RequestParam Integer id, Model model) {
        model.addAttribute("result", restcontroller.getGamesById(id).getBody());
        return "game";
    }
    
}
