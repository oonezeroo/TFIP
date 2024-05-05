package day26boardgames.day26boardgames.service;

import java.util.Date;
import java.util.List;

import org.bson.Document;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import day26boardgames.day26boardgames.exception.GameNotFoundException;
import day26boardgames.day26boardgames.model.Comments;
import day26boardgames.day26boardgames.model.Game;
import day26boardgames.day26boardgames.repo.CommentRepo;
import jakarta.json.Json;
import jakarta.json.JsonArray;
import jakarta.json.JsonObject;
import jakarta.json.JsonObjectBuilder;

@Service
public class CommentService {
    

    @Autowired
    private CommentRepo repo;

    public String createNewReview(Comments comments) throws GameNotFoundException{
        String newObjectId = repo.createReview(comments);
        if (newObjectId == null) {
            throw new GameNotFoundException("Game not found with the ID of " + comments.getGame_id());
        }
        return newObjectId;
    }

    public String updateReview(String id, String comments, Integer rating) throws GameNotFoundException{
        String updatedComments = repo.updateReview(id, comments, rating);
        if (updatedComments == null) {
            throw new GameNotFoundException("Review not found with ID of " + id);
        }
        System.out.println("updated");
        return updatedComments;
    }

    public String getLatestReview(String id){
        List<Document> results = repo.getLatestReview(id);
        Document result = results.getFirst();
        Boolean reviewEdited = false;
        if (result.getList("edited", Document.class) != null) {
            reviewEdited = true;
        }
        JsonObject json = Json.createObjectBuilder().add("user", result.getString("user"))
                                                              .add("rating", result.getInteger("rating"))
                                                              .add("comments", result.getString("comments"))
                                                              .add("gid", result.getInteger("gid"))
                                                              .add("posted", result.getDate("posted").getTime())
                                                              .add("name", result.getString("name"))
                                                              .add("edited", reviewEdited)
                                                              .add("timestamp", new Date().getTime())
                                                              .build();
        return json.toString();
    }

    public String getReviewWithHistory(String id) throws JsonProcessingException{
        List<Document> results = repo.getReviewWithHistory(id);
        Document result =results.getFirst();
        result.append("timestamp", new Date());
        ObjectMapper mapper = new ObjectMapper();
        String json = mapper.writeValueAsString(result);
        return json; 
    }

    public String getGameWithReviews(String id) throws JsonProcessingException{
        List<Document> results = repo.getGameWithReviews(Integer.parseInt(id));
        Document result = results.getFirst();
        result.append("timestamp", new Date());
        ObjectMapper mapper = new ObjectMapper();
        String json = mapper.writeValueAsString(result);
        return json;
    }
}
