package paf.mockassessment.restcontroller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.json.JsonArray;
import paf.mockassessment.service.RestaurantService;

@RestController
@RequestMapping("/api")
public class RestaurantRestController {
    
    @Autowired
    private RestaurantService service;

    @GetMapping(path="/cuisine", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<String> getAllcuisines(){
        return ResponseEntity.ok().body(service.getAllcuisines().toString());
    }
}