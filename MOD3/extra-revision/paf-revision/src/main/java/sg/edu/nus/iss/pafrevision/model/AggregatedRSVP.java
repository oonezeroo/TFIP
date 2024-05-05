package sg.edu.nus.iss.pafrevision.model;

import java.util.List;

import org.bson.Document;


import jakarta.json.Json;
import jakarta.json.JsonObject;
import jakarta.json.JsonValue;

public class AggregatedRSVP {
    private String id;
    private List<String> foodType;
    private Integer count;
    
    public AggregatedRSVP() {
    }
    public AggregatedRSVP(String id, List<String> foodType, Integer count) {
        this.id = id;
        this.foodType = foodType;
        this.count = count;
    }
    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public List<String> getFoodType() {
        return foodType;
    }
    public void setFoodType(List<String> foodType) {
        this.foodType = foodType;
    }
    public Integer getCount() {
        return count;
    }
    public void setCount(Integer count) {
        this.count = count;
    }

    public static AggregatedRSVP create(Document doc){
        AggregatedRSVP rsvp = new AggregatedRSVP();
        rsvp.setId(doc.getString("_id"));
        rsvp.setCount(doc.getInteger("count"));
        rsvp.setFoodType(doc.getList("foodType", String.class));
        return rsvp;
    }

    public JsonObject toJSON(){
        return Json.createObjectBuilder()
            .add("id", id)
            .add("count", count)
            .add("foodTypes", foodType.toString())
            .build();
    }
}
