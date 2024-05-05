package day29.day29.repo;

import java.util.List;

import org.bson.Document;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.aggregation.Aggregation;
import org.springframework.data.mongodb.core.aggregation.LookupOperation;
import org.springframework.data.mongodb.core.aggregation.MatchOperation;
import org.springframework.data.mongodb.core.aggregation.ProjectionOperation;
import org.springframework.data.mongodb.core.aggregation.SortOperation;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.stereotype.Repository;

@Repository
public class GameRepo {
    @Autowired
    MongoTemplate template;
    
public List<Document> findGameByName(String name){
    MatchOperation  matchName = Aggregation.match(Criteria.where("name").regex(name, "i"));
    

    // {$sort: {ranking: -1}},
    SortOperation sortByRanking = Aggregation.sort(Sort.by(Direction.DESC, "ranking"));

    //  {$project: {_id: 0, _id: "$gid", name: 1, year: 1, ranking: 1, users_rated: 1, url: 1, image: 1, comments: 1}}
    ProjectionOperation selectedFields = Aggregation.project().andInclude("name", "year", "ranking", "users_rated", "url", "image").and("gid").as("_id");


    //  {$lookup: {
    //     from: 'comments',
    //     foreignField: 'gid',
    //     localField: 'gid',
    //     pipeline: [{$limit: 5}, {$sort: {rating: -1}}],
    //     as: 'comments'
    // }}

    LookupOperation lookup = Aggregation.lookup().from("comments ").localField("_id").foreignField("gid").pipeline(Aggregation.sort(Sort.by(Direction.DESC, "rating")), Aggregation.limit(5)).as("comments");
    
    Aggregation pipeline = Aggregation.newAggregation(matchName, sortByRanking, selectedFields, lookup);

    return template.aggregate(pipeline, "games", Document.class).getMappedResults();
    


    
}
   
}
