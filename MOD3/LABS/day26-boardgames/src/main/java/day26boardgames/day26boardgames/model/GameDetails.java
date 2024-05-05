package day26boardgames.day26boardgames.model;

import java.time.LocalDateTime;
import java.util.Date;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Field;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class GameDetails {

    @Id
    private String game_id;

    private String name;
    private Integer year;
    private Integer ranking;
    private Double average;
    private Integer users_rated;
    private String url;

    @Field("image")
    private String thumbnail;
    private Date timestamp = new Date();

        public String toJsonString() {

        ObjectMapper mapper = new ObjectMapper();

        String jsonString = "";
        try {
            jsonString = mapper.writeValueAsString(this);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        };

        return jsonString;
    }
}
