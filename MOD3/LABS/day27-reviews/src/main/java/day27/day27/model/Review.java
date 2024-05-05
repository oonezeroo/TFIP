package day27.day27.model;

import java.util.List;


import org.springframework.data.annotation.Id;

import jakarta.json.Json;
import jakarta.json.JsonArrayBuilder;
import jakarta.json.JsonObject;
import jakarta.json.JsonObjectBuilder;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Review extends EditedComment{
    @Id
    private Integer reviewId;
    private Integer gameId;
    private String gameName;
    private String user;

    private List<EditedComment> edited;


    public JsonObject toJson(){
        return Json.createObjectBuilder().add("gameId", getGameId()).add("user", getUser()).add("gameName", getGameName()).add("rating", getRating()).add("comment", getComment()).add("posted", getPosted().toString()).build();
    }

    public JsonObject toJsonEditedList(){
       
            JsonArrayBuilder builder = Json.createArrayBuilder();
            List<JsonObjectBuilder> editedComments = this.getEdited().stream().map(t -> toJsonString()).toList();

           for (JsonObjectBuilder jsonObjectBuilder : editedComments) {
            builder.add(jsonObjectBuilder);
           }

        return Json.createObjectBuilder().add("gameId", getGameId()).add("user", getUser()).add("gameName", getGameName()).add("rating", getRating()).add("comment", getComment()).add("posted", getPosted().toString()).add("edited", builder).build();
    
       
    }
    
}
