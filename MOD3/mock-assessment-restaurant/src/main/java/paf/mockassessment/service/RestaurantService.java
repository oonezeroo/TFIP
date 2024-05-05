package paf.mockassessment.service;

import org.bson.Document;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.json.Json;
import jakarta.json.JsonArray;
import jakarta.json.JsonArrayBuilder;
import jakarta.json.JsonObject;
import paf.mockassessment.repo.RestaurantRepo;

@Service
public class RestaurantService {
    

    @Autowired
    private RestaurantRepo repo;

    public JsonObject getAllcuisines(){
            JsonArrayBuilder builder = Json.createArrayBuilder();
        for (Document document : repo.getAllcuisines()) {
            builder.add(document.getString("_id"));
        }
        JsonArray cuisinesArray = builder.build();
        return Json.createObjectBuilder().add("cuisine", cuisinesArray).build();
    }
}
