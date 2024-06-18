package route.self_practice.restcontroller;

import org.springframework.web.bind.annotation.RestController;

import route.self_practice.repo.MovieRepo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping(path="/api", produces = MediaType.APPLICATION_JSON_VALUE)
@CrossOrigin
public class MovieRestController {

    @Autowired
    private MovieRepo repo;

    @GetMapping(path="/movies")
    public ResponseEntity<String> getMovieByName(@RequestParam String q){
        return ResponseEntity.ok(repo.getMovieByTitle(q));
    }
    
}
