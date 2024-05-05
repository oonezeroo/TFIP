package day27.day27.model;

import java.time.LocalDateTime;

import jakarta.json.Json;
import jakarta.json.JsonObject;
import jakarta.json.JsonObjectBuilder;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EditedComment {
    private String cid;
    private Integer rating;
    private String comment;
    private LocalDateTime posted;

    public JsonObjectBuilder toJsonString(){
        return  Json.createObjectBuilder().add("rating", getRating()).add("comment", getComment()).add("posted", getPosted().toString());
    }
    
}
