package day26boardgames.day26boardgames.repo;


import java.util.Date;
import java.util.List;


import org.bson.Document;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.aggregation.Aggregation;
import org.springframework.data.mongodb.core.aggregation.AggregationResults;
import org.springframework.data.mongodb.core.aggregation.ArrayOperators;
import org.springframework.data.mongodb.core.aggregation.GroupOperation;
import org.springframework.data.mongodb.core.aggregation.LookupOperation;
import org.springframework.data.mongodb.core.aggregation.MatchOperation;
import org.springframework.data.mongodb.core.aggregation.ProjectionOperation;
import org.springframework.data.mongodb.core.aggregation.SortOperation;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Repository;


import com.mongodb.client.result.UpdateResult;

import day26boardgames.day26boardgames.Util.Util;
import day26boardgames.day26boardgames.exception.GameNotFoundException;
import day26boardgames.day26boardgames.model.Comments;
import day26boardgames.day26boardgames.model.Game;

@Repository
public class CommentRepo {
    @Autowired
    private MongoTemplate template;

    // db.reviews.updateOne(
    // {gid: 34277},
    // {$set:   
    //      {
    //         user: "Mary",
    //         rating: 3,
    //         comment: "Super exciting",
    //         gid: 34277,
    //         posted: "2023-06-17T03:19:27.766Z",
            
    //       },
    //   $setOnInsert: {
    //      name: db.games.findOne({gid: 34277}).name
    //  }
    //   },

    // {upsert: true})

    public String createReview(Comments comments) throws GameNotFoundException{
        Query query = new Query(Criteria.where("gid").is(comments.getGame_id()));
        List<Document> game = template.find(query, Document.class, Util.COLLECTION_NAME);

        if (game.isEmpty()) {
           return null;
        }

        Document doc = new Document().append("user", comments.getName())
                                    .append("rating", comments.getRating())
                                    .append("comments", comments.getComment())
                                    .append("posted", comments.getPosted())
                                    .append("gid", comments.getGame_id())
                                    .append("name", getGameNameById(comments.getGame_id()));
        Document results = template.insert(doc, "reviews");
        return results.toString();
    }

    public String getGameNameById(Integer id){
        Query query = Query.query(Criteria.where("gid").is(id));
        query.fields().include(Util.GAME_NAME);
        List<Game> name = template.find(query, Game.class,  Util.COLLECTION_NAME);
        return name.getFirst().getName().toString();
    }


    // db.reviews.updateOne(
    // {_id: ObjectId("662dcc2889ee0950ffdf19b0")},
    // {$set: {
    //     comments: "nice",
    //     rating: 2,
    //     posted: ISODate("2024-04-28T04:20:02.870+0000")
    // },
    // $push: {edited: { comments: "nice",
    //     rating: 2,
    //     posted: ISODate("2024-04-28T04:20:02.870+0000")}}
    // })
    
    

    public String updateReview(String id, String comments, Integer rating){
        Query query = Query.query(Criteria.where("_id").is(new ObjectId(id)));
        List<Document> comment = template.find(query, Document.class, "reviews");
        if (comment.isEmpty()) {
            return null;
        }
        Document updateDoc = new Document().append("comments", comments).append("rating", rating).append("posted", new Date());
        Update update = new Update().set("comments", comments)
                                    .set("rating", rating)
                                    .set("posted", new Date())
                                    .push("edited", updateDoc);

        UpdateResult results = template.updateFirst(query, update, "reviews");

        return results.toString();
    }


    // db.reviews.aggregate([
    //     {$match: 
    //         {_id: ObjectId("662dcc7989ee0950ffdf19b9")}
    //     },
    //     {
    //         $project: {
    //         _id: 0, user: 1, rating: 1, comments: 1, gid: 1, posted: 1, 
    //         edited: {
    //                 $cond: {
    //                     if: { $ifNull: ["$edited", false] },
    //                     then: true,
    //                     else: false
    //                 }
    //             }
    //                   }
    //     },
    //     { $addFields: { timestamp: new Date() } }
    // ])


    public List<Document> getLatestReview(String id){
        Query query = Query.query(Criteria.where("_id").is(new ObjectId(id)));    
                          
        return template.find(query, Document.class, "reviews");
    }

    public List<Document> getReviewWithHistory(String id){
        MatchOperation match = Aggregation.match(Criteria.where("_id").is(new ObjectId(id)));
        ProjectionOperation project = Aggregation.project("user", "rating", "comments", "gid", "posted", "name", "edited").andExclude("_id");
        Aggregation pipeline = Aggregation.newAggregation(match, project);
        AggregationResults<Document> results = template.aggregate(pipeline, "reviews", Document.class);
        return results.getMappedResults();
    }

//     db.games.aggregate([
//     {$match: {gid: 34277}},
//     {$lookup: 
//         {
//             from: "reviews",
//             foreignField: "gid",
//             localField: "gid",
//             as: "reviews"
//         }
//     }
// ])

    public List<Document> getGameWithReviews(Integer id){
        MatchOperation match = Aggregation.match(Criteria.where("gid").is(id));
        LookupOperation lookup = Aggregation.lookup("reviews", "gid", "gid", "reviews");
        Aggregation pipeline = Aggregation.newAggregation(match, lookup);
        AggregationResults<Document> results = template.aggregate(pipeline, "games",Document.class);
        return results.getMappedResults();
    }



//     db.comments.aggregate([
//     {$sort: {rating: -1}},
//     {$group:
//         {
//             _id: "$gid",     
//             rating: {$max: "$rating"},
//             user: {$first: "$user"},
//             comment:{$first: "$c_text"},
//             review_id: {$first: "$c_id"}
            
//         }
        
//     },
//     {$lookup:
//         {
//             from: "games",
//             foreignField: "gid",
//             localField: "_id",
//             as: "game"
//         }
//     },
//     {$project:
//         {
//             _id: 1,
//             name: { $arrayElemAt: ["$game.name", 0] },
//             rating: 1,
//             user: 1,
//             comment: 1,
//             review_id: 1
//         }
//     }
    
// ])

public List<Document> getHighestRatedGame(){
    SortOperation sort = Aggregation.sort(Sort.by(Direction.DESC, "rating"));
    GroupOperation group = Aggregation.group("gid").max("rating").as("rating").first("user").as("user").first("c_text").as("comment").first("c_id").as("review_id");
    LookupOperation lookup = Aggregation.lookup("games", "_id", "gid", "game");
    ProjectionOperation project = Aggregation.project("_id", "rating", "user", "comment", "review_id").and(ArrayOperators.ArrayElemAt.arrayOf("game.name").elementAt(0)).as("name");
    Aggregation pipeline = Aggregation.newAggregation(sort, group, lookup, project);
    AggregationResults<Document> results = template.aggregate(pipeline, "comments", Document.class);
    return results.getMappedResults();
}

}
