package nus.edu.iss.day16workshop.repo;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.redis.core.HashOperations;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Repository;

import nus.edu.iss.day16workshop.Util.Util;
import nus.edu.iss.day16workshop.model.Game;

@Repository
public class GameRepo {

    // @Autowired
    // @Qualifier(Util.REDIS_TWO)
    // RedisTemplate<String, Game> template; //(since using hashop dont need to write this and)
    // HashOperations<String, String, Game> hashOps;// based on hashOps.put(Util.KEY_GAME, game.getGameId(), game); below
    


    @Autowired
    @Qualifier(Util.REDIS_TWO)
    RedisTemplate<String, Game> template;
    
    HashOperations<String, String, Game> hashOps;
    // public void test(){
    //     // HashOperations hashOps = template.opsForHash();  //(since using hashop dont need to write this and)
    // }

    // CREATE in redismap
    public void saveGame(Game game){
        hashOps = template.opsForHash();
        hashOps.putIfAbsent(Util.KEY_GAME, game.getGameId(), game);

    }

    // READ (from redis map)
    public Map<String, Game> getAllGames(){
        hashOps = template.opsForHash();
        return hashOps.entries(Util.KEY_GAME);
    }

    // READ one specific record from redis map
    public Game getGameById(String gameId){
        hashOps = template.opsForHash();
        return hashOps.get(Util.KEY_GAME, gameId);
    }


    // UPDATE a specific record in the redis map
    public void updateGame(Game game){
        hashOps = template.opsForHash();
        hashOps.put(Util.KEY_GAME, game.getGameId(), game);
    }

    // DELTE operiations of a record in redis map

    public void deleteGame(String gameId){
        hashOps = template.opsForHash();
        hashOps.delete(Util.KEY_GAME, gameId);
    }

    // ====== CAN TEST THIS using cmd line runner =====
    
}
