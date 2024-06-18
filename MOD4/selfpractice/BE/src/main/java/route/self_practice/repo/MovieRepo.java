package route.self_practice.repo;

import java.util.List;

import org.bson.Document;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.aggregation.Aggregation;
import org.springframework.data.mongodb.core.aggregation.LookupOperation;
import org.springframework.data.mongodb.core.aggregation.MatchOperation;
import org.springframework.data.mongodb.core.aggregation.ProjectionOperation;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.stereotype.Repository;

@Repository
public class MovieRepo {
    
    @Autowired
    MongoTemplate template;


// db.movies.aggregate([
//     {$match: {_id: 1}},
//     {$lookup: 
//         {
//             from: "reviews",
//             foreignField: "movie_id",
//             localField: "_id",
//             as: "reviews"
            
//         }
//     }
// ])

public String getMovieByTitle(String title){
    MatchOperation match = Aggregation.match(Criteria.where("Title").regex(title, "i"));
    LookupOperation lookup = Aggregation.lookup("reviews", "movie_id", "_id", "reviews");
    ProjectionOperation project = Aggregation.project("_id", "Title");
    Aggregation pipeline = Aggregation.newAggregation(match, lookup, project);
    List<Document> results = template.aggregate(pipeline, "movies", Document.class).getMappedResults();

    return results.toString();
}


}
