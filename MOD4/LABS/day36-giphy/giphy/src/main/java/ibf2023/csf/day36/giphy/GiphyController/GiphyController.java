package ibf2023.csf.day36.giphy.GiphyController;

import java.util.List;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import ch.qos.logback.classic.Logger;
import ibf2023.csf.day36.giphy.models.Giphy;
import ibf2023.csf.day36.giphy.service.GiphyService;
import jakarta.json.Json;
import jakarta.json.JsonArray;

@RestController
@RequestMapping(path="/api", produces = MediaType.APPLICATION_JSON_VALUE)
public class GiphyController {


    

    @Autowired
    private GiphyService service;
    

    @GetMapping("/search")
    public ResponseEntity<String> search(@RequestParam(required=true) String q, @RequestParam(defaultValue="10") int limit){
        

        JsonArray result = Json.createArrayBuilder(service.search(q, limit)).build();
        return ResponseEntity.ok(result.toString());
    }
}
