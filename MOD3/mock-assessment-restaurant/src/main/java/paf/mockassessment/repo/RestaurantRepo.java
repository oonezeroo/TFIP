package paf.mockassessment.repo;

import java.util.List;

import org.bson.Document;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.aggregation.Aggregation;
import org.springframework.data.mongodb.core.aggregation.AggregationResults;
import org.springframework.data.mongodb.core.aggregation.GroupOperation;
import org.springframework.data.mongodb.core.aggregation.ProjectionOperation;
import org.springframework.data.mongodb.core.aggregation.SortOperation;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class RestaurantRepo {

    @Autowired
    MongoTemplate template;

    public List<Document> getAllcuisines() {
        GroupOperation group = Aggregation.group("cuisine");
      
        SortOperation sort = Aggregation.sort(Sort.by(Direction.DESC, "cuisine"));
        Aggregation pipeline = Aggregation.newAggregation(group, sort);
        AggregationResults<Document> results = template.aggregate(pipeline, "restaurants", Document.class);
        return results.getMappedResults();
    }
}
