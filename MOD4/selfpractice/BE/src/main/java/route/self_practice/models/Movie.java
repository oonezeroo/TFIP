package route.self_practice.models;

import org.springframework.data.mongodb.core.mapping.Field;

public class Movie {

    Integer id;
    @Field("Title")
    String title;
}
