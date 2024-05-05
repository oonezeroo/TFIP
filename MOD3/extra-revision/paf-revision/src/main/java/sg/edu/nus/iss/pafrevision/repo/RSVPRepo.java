package sg.edu.nus.iss.pafrevision.repo;

import java.math.BigInteger;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

import org.bson.Document;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.aggregation.Aggregation;
import org.springframework.data.mongodb.core.aggregation.AggregationResults;
import org.springframework.data.mongodb.core.aggregation.GroupOperation;
import org.springframework.data.mongodb.core.aggregation.SortOperation;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.jdbc.support.rowset.SqlRowSet;
import org.springframework.stereotype.Repository;

import sg.edu.nus.iss.pafrevision.model.AggregatedRSVP;
import sg.edu.nus.iss.pafrevision.model.RSVP;

import static sg.edu.nus.iss.pafrevision.repo.Queries.*;

@Repository
public class RSVPRepo {
    

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private MongoTemplate mongoTemplate;


    // retieve all from rsvp db
    // all record filter by name
    
    public List<RSVP> getAllRSVP(String s){
        final List<RSVP> rsvps = new LinkedList<>();
        SqlRowSet rs = null;
        if (s == null || s.isEmpty()) {
            rs = jdbcTemplate.queryForRowSet(SQL_SELECT_ALL_RSVP);
        }else {
            rs = jdbcTemplate.queryForRowSet(SQL_SELECT_RSVP_BY_NAME);
        } 
        while (rs.next()) {
            rsvps.add(RSVP.create(rs));
        }
        return rsvps;
    }

    public RSVP searchRSVPbyEmail(String email){
        SqlRowSet rs = jdbcTemplate.queryForRowSet(SQL_SEARCH_RSVP_BY_EMAIL);
        if (rs.next()) {
            return RSVP.create(rs);
        }
        return null;
    }

    public RSVP insertRSVP(RSVP rsvp){ // json string has been mapped in controller into RSVP object
        KeyHolder keyholder = new GeneratedKeyHolder();
        try{
            jdbcTemplate.update(conn-> {
                PreparedStatement ps = conn.prepareStatement(SQL_INSERT_RSVP, // insert rsvp and get primary key
                                Statement.RETURN_GENERATED_KEYS);
                ps.setString(1, rsvp.getName());
                ps.setString(2, rsvp.getEmail());
                ps.setString(3, rsvp.getPhone());
                ps.setTimestamp(4, 
                    new Timestamp(rsvp.getConfirmationDate()
                    .toDateTime().getMillis()));
                ps.setString(5, rsvp.getComments());
                ps.setString(6, rsvp.getFoodType());
                return ps;
            }, keyholder);
            BigInteger primaryKeyVal = (BigInteger)keyholder.getKey();
            rsvp.setId(primaryKeyVal.intValue());
            if(rsvp.getId() > 0){ // if mysql successfully generate ID, set in object
                rsvp.setConfirmationDate(null);
                mongoTemplate.save(rsvp, "rsvp"); // save the object with id to Mongo
            }
        }catch(DataIntegrityViolationException e){ 
            // if violates data integrity like duplicated pri key, it will reset all obj attr and update data in Mongo instead
            RSVP existingRSVP = searchRSVPbyEmail(rsvp.getEmail()); 
            existingRSVP.setName(rsvp.getName());
            existingRSVP.setName(rsvp.getName());
            existingRSVP.setComments(rsvp.getComments());
            existingRSVP.setPhone(rsvp.getPhone());
            existingRSVP.setConfirmationDate(rsvp.getConfirmationDate());
            if(updateRSVP(existingRSVP)){
                rsvp.setId(existingRSVP.getId());
            }
        }
        
        return rsvp;
    }

    public boolean updateRSVP(RSVP rsvp){
        int rows = jdbcTemplate.update(SQL_UPDATE_RSVP, 
            rsvp.getName(), rsvp.getEmail(), rsvp.getPhone(), 
            new Timestamp(rsvp.getConfirmationDate().toDateTime().getMillis()), 
            rsvp.getComments(), rsvp.getFoodType(), rsvp.getEmail());
        if(rows > 0){
            rsvp.setConfirmationDate(null);
            mongoTemplate.save(rsvp, "rsvp");
            return true;
        }
        return false;
    }

    public int getTotalRSVP(){
        SqlRowSet rs = jdbcTemplate.queryForRowSet(SQL_TOTAL_CNT_RSVP);
        if(rs.next()){
            return rs.getInt("total");
        }
        return 0;
    }

    public List<AggregatedRSVP> aggregateRSVPByFoodType(){
        List<AggregatedRSVP> aggregateRSVPs = new LinkedList<>();
        
        GroupOperation grpByFoodTypeOpr = Aggregation
                    .group("foodType")
                    .push("foodType").as("foodType")
                    .count().as("count");
            
        SortOperation sortByCount = Aggregation.sort(
                    Sort.by(Direction.DESC, "count")); 
                    
        Aggregation pipeline = Aggregation.newAggregation(grpByFoodTypeOpr, sortByCount);

        // aggregating all docs in "rsvp" collection, group the records in Mongo by foodType with count
        AggregationResults results = mongoTemplate.aggregate(pipeline, "rsvp", Document.class);
        
        Iterator<Document> cursor = results.iterator(); // Agg results is likely a container of documents that need to be iterated
        while(cursor.hasNext()){
            Document doc = cursor.next();
            aggregateRSVPs.add(AggregatedRSVP.create(doc));
        }
        return aggregateRSVPs; // return a list of java object
    }
}
