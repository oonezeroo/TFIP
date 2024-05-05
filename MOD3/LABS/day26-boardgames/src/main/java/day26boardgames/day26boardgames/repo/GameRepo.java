package day26boardgames.day26boardgames.repo;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.aggregation.Aggregation;
import org.springframework.data.mongodb.core.aggregation.AggregationResults;
import org.springframework.data.mongodb.core.aggregation.GroupOperation;
import org.springframework.data.mongodb.core.aggregation.LookupOperation;
import org.springframework.data.mongodb.core.aggregation.MatchOperation;
import org.springframework.data.mongodb.core.aggregation.UnwindOperation;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Repository;

import day26boardgames.day26boardgames.Util.Util;
import day26boardgames.day26boardgames.model.Game;
import day26boardgames.day26boardgames.model.GameDetails;



@Repository
public class GameRepo {
    

    @Autowired
    private MongoTemplate template;


    public List<Game> getGamesByName(String name, Integer limit, Integer offset){

        Query query = Query.query(Criteria.where(Util.GAME_NAME)
                           .regex(name, "i"))
                           .with(Sort.by(Direction.DESC, Util.GAME_NAME))
                           .limit(limit)
                           .skip(offset);

        query.fields().include(Util.GAME_NAME, Util.GAME_ID);
    
		return template.find(query, Game.class, Util.COLLECTION_NAME);
    }


    public List<Game> findGameByRanking(Integer ranking, Integer limit, Integer offset){
        
        Query query = Query.query(Criteria.where(Util.GAME_RANKING).is(ranking));

        query.fields().include(Util.GAME_NAME, Util.GAME_ID);

		return template.find(query, Game.class, Util.COLLECTION_NAME);
    }


    public List<GameDetails> getGameById(Integer id){
        // Query query = Query.query(Criteria.where("_id").is(id));
        MatchOperation match = Aggregation.match(Criteria.where("gid").is(id));
        LookupOperation lookup = Aggregation.lookup("comments", "gid", "gid", "comments");
        UnwindOperation unwind = Aggregation.unwind("comments");
        GroupOperation group = Aggregation.group("gid")
                                          .first("name").as("name")
                                          .first("year").as("year")
                                          .first("ranking").as("ranking")
                                          .avg("comments.rating").as("average")
                                          .first("users_rated").as("users_rated")
                                          .first("url").as("url")
                                          .first("image").as("image");
                                                    
        Aggregation pipeline = Aggregation.newAggregation(match, lookup, unwind, group);

        AggregationResults<GameDetails> results = template.aggregate(pipeline, Util.COLLECTION_NAME, GameDetails.class);
        
        return results.getMappedResults();
    }
}
