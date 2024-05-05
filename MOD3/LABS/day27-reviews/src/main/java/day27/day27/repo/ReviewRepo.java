package day27.day27.repo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Repository;

import com.mongodb.client.result.UpdateResult;

import day27.day27.model.Review;

@Repository
public class ReviewRepo {
    
    @Autowired
    MongoTemplate mt;

    // write create review function, use mongotemplete.insert

    // get review by id

    // get review by user
     
    public long updateReview(Review r){
        Query query = new Query();
        query.addCriteria(Criteria.where("_id").is(r.getReviewId()));

        Update update = new Update().set("rating", r.getRating()).set("comment", r.getComment()).set("posted", r.getPosted()).set("edited", r.getEdited());

        UpdateResult result = mt.updateMulti(query, update, Review.class, "comments");
        return result.getModifiedCount();


    }

}
