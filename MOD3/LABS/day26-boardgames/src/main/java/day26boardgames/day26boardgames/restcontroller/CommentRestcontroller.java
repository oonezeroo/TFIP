package day26boardgames.day26boardgames.restcontroller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.core.JsonProcessingException;

import day26boardgames.day26boardgames.model.Comments;
import day26boardgames.day26boardgames.model.UpdateComments;
import day26boardgames.day26boardgames.service.CommentService;


@RestController
@RequestMapping("/api")
public class CommentRestcontroller {
    

    @Autowired
    private CommentService service;

    @PostMapping("/create")
    public ResponseEntity<String> createNewReview(Comments comments){
        return ResponseEntity.ok().body(service.createNewReview(comments));
    }

    @PutMapping(path="/update/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<String> updateReview(@PathVariable String id, @RequestBody UpdateComments updatedComments){
        return ResponseEntity.ok().body(service.updateReview(id, updatedComments.getComments(), updatedComments.getRating()));
    }

    @GetMapping(path="/review/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<String> getLatestReview(@PathVariable String id){
        return ResponseEntity.ok().body(service.getLatestReview(id));
    }

    @GetMapping(path="/review/{id}/history", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<String> getReviewWithHistory(@PathVariable String id) throws JsonProcessingException{
        return ResponseEntity.ok().body(service.getReviewWithHistory(id));
    }

    @GetMapping(path="/game/{id}/reviews", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<String> getGameWithReview(@PathVariable String id) throws JsonProcessingException{
        return ResponseEntity.ok().body(service.getGameWithReviews(id));
    }
}
