package day26boardgames.day26boardgames.service;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cglib.core.Local;
import org.springframework.stereotype.Service;

import day26boardgames.day26boardgames.exception.GameNotFoundException;
import day26boardgames.day26boardgames.model.Game;
import day26boardgames.day26boardgames.model.GameDetails;
import day26boardgames.day26boardgames.model.GamesFinding;
import day26boardgames.day26boardgames.repo.GameRepo;

@Service
public class GameService {
    

    @Autowired
    private GameRepo repo;

    public String findGameByName(String name, Integer limit,  Integer offset)throws GameNotFoundException{
        List<Game> finding = repo.getGamesByName(name, limit, offset);
        if (offset == null) { offset = 0;}
        if (limit == null) { limit = 25;}
        Integer count = finding.size();
        Date timestamp = new Date();

        GamesFinding gamesFinding = new GamesFinding(finding, offset, limit, count, timestamp);

        if (finding.isEmpty()) {
            throw new GameNotFoundException("No games found with the name of " + name);
        }
        return gamesFinding.toJsonString();
    }

    public String findGameByRanking(Integer ranking, Integer limit, Integer offset) throws GameNotFoundException{
        List<Game> finding = repo.findGameByRanking(ranking, limit, offset);
        if (offset == null) { offset = 0;}
        if (limit == null) { limit = 25;}
        Integer count = finding.size();
        Date timestamp = new Date();

        GamesFinding result = new GamesFinding(finding, offset, limit, count, timestamp);

        if (finding.isEmpty()) {
            throw new GameNotFoundException("No games found with the rank of " + ranking);
        }

        return result.toJsonString();
    }

    public String findGameById(Integer id) throws GameNotFoundException{
        List<GameDetails> games = repo.getGameById(id);
        if (games.isEmpty()) {
            throw new GameNotFoundException("No games found with id, " + id);
        }
        return games.getFirst().toJsonString();
    }

  
    
}
