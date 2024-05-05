package day26boardgames.day26boardgames.restcontroller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;


import day26boardgames.day26boardgames.service.GameService;

@RestController
@RequestMapping("/api")
public class GameRestcontroller {

    @Autowired
    private GameService gameService;

    @GetMapping(path= "/searchname", produces = MediaType.APPLICATION_PROBLEM_JSON_VALUE)
    public ResponseEntity<String> getGamesByName(String name, Integer limit, Integer offset){
        String game = gameService.findGameByName(name, limit, offset);
        // if (game == null) {
        //     return ResponseEntity.notFound().build();
        // }
        return ResponseEntity.ok().body(game);
    }

    @GetMapping("/searchrank")
    public ResponseEntity<String> getGamesByRank(Integer ranking, Integer limit, Integer offset){
        String game = gameService.findGameByRanking(ranking, limit, offset);
        // if (game == null) {
        //     return ResponseEntity.notFound().build();
        // }
        return ResponseEntity.ok().body(game);
    }

    @GetMapping("/searchid")
    public ResponseEntity<String> getGamesById(Integer id){
        String gameDetails = gameService.findGameById(id);
        // if (gameDetails == null) {
        //     return ResponseEntity.notFound().build();
        // }
        return ResponseEntity.ok().body(gameDetails);
    }
}
