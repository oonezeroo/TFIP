package nus.edu.iss.day16workshop.service;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import nus.edu.iss.day16workshop.model.Game;
import nus.edu.iss.day16workshop.repo.GameRepo;

@Service
public class GameService {
    

    @Autowired
    GameRepo gameRepo;

    // create
    public void createGame(Game game){
        gameRepo.saveGame(game);
    }

    // get
    public Map<String, Game> getGameList(){
        return gameRepo.getAllGames();
    }

    // get game id
    public Game getGameId(String gameId){
        return gameRepo.getGameById(gameId);
    }


    // update
    public void updateGame(Game game){
        gameRepo.updateGame(game);
    }

    // delete
    public void deleteGame(String gameID){
        gameRepo.deleteGame(gameID);
    }

}
