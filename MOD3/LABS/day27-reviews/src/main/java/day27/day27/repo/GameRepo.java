package day27.day27.repo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Repository;

import com.mongodb.client.result.DeleteResult;
import com.mongodb.client.result.UpdateResult;

import day27.day27.model.Game;

@Repository
public class GameRepo {
    
    @Autowired
    MongoTemplate mt;

    public List<Game> getAll(){
        List<Game> gameList = mt.findAll(Game.class, "boardgames");
        return gameList;
    }

    public List<Game> getPaginatedGameList(int limit, int offset){
        Query query = new Query();
        query.skip(limit * offset);
        query.limit(limit);


        List<Game> gameList = mt.find(query, Game.class, "boardgames");
        return gameList;
    }

    public Game createGame(Game g){
        Game createGame = mt.save(g);
        return createGame;
    }

    public long updateGame(Game g){
        Query query = Query.query(Criteria.where("_id").is(g.getGid()));

        Update update = new Update().set("name", g.getName()).set("rating", g.getRating()).set("userRating", g.getUserrating()).set("year", g.getYear());

        UpdateResult updateResult = mt.updateMulti(query, update, Game.class, "boardgames");

        return updateResult.getModifiedCount();
    }

    public long deleteGame(int id){
        Query query = Query.query(Criteria.where("_id").is(id));

        DeleteResult deleteResult = mt.remove(query, "boardgames");

        return deleteResult.getDeletedCount();
    }

    public List<Game> findGameByName(String name){
        Query query = Query.query(Criteria.where("name").is(name));
        return mt.find(query, Game.class, "boardgames");

    }
}
