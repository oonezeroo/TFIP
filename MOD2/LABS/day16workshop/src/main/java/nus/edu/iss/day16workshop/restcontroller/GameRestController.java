package nus.edu.iss.day16workshop.restcontroller;

import java.io.StringReader;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.json.Json;
import jakarta.json.JsonObject;
import jakarta.json.JsonReader;
import nus.edu.iss.day16workshop.model.Game;
import nus.edu.iss.day16workshop.service.GameService;

@RestController
@RequestMapping(path = "/api/games")
public class GameRestController {
    
    @Autowired
    GameService gameService;

    // create POST
    @PostMapping("")
    public ResponseEntity<String> postMethodNameGame(@RequestBody String requestPayload) throws ParseException{
        JsonReader jReader = Json.createReader(new StringReader(requestPayload));
        JsonObject jObject = jReader.readObject();
        
        Game game = new Game();
        game.setGameId(jObject.getString("gameId"));
        game.setHomeTeam(jObject.getString("homeTeam"));
        game.setOppTeam(jObject.getString("oppTeam"));
        game.setVenue(jObject.getString("venue"));
        String gameDate = jObject.getString("gameDate");
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
        Date gDate = sdf.parse(gameDate);
        game.setGameDate(gDate);
        System.out.println("Post Game: " + game.getClass().getName());
        gameService.createGame(game);
        System.out.println("Post Game: " + game);

        // gameService.createGame(requestPayload);
       
        // add and modify it to fit day 16 workshop

        return ResponseEntity.ok("game created succeddfully");
    }

    // read - get all GET

    @GetMapping("")
    public ResponseEntity<List<Game>> getAllGames() {

        Map<String, Game> games = gameService.getGameList();

        List<Game> gameList = new ArrayList<>(games.values());

        // for (Map.Entry<String, Game> game : games.entrySet()) {
        //     gameList.add(game.getValue());
        // }

        return ResponseEntity.ok().body(gameList);
    }

    // read - get by ID GET

    @GetMapping("/{game-id}")
    public ResponseEntity<Game> getGameById(@PathVariable("game-id" ) String gameId ){
        Game game = gameService.getGameId(gameId);
        return new ResponseEntity<Game>(game, HttpStatus.OK);
    }

    // update PUT

    @PutMapping("")
    public ResponseEntity<Boolean> updateGame(@RequestBody Game payload){
        gameService.updateGame(payload);

        return ResponseEntity.ok(true);
    }

    // delete DELETE
    @DeleteMapping("/{game-id}")
    public ResponseEntity<Boolean> deleteGame(@PathVariable("game-id") String gameId){
        gameService.deleteGame(gameId);
        return ResponseEntity.ok(true);
    }
}
