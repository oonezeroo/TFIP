package day26boardgames.day26boardgames.model;

import java.util.Date;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Field;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Comments {

    @Field("user")
    @NotNull(message = "Cannot be blank")
    private String name;

    @Min(value = 0)
    @Max(value = 10, message = "Maximum rating is 10")
    private Integer rating;

    private String comment;

    @Field("gid")
    private Integer game_id;

    private Date posted = new Date();

}
