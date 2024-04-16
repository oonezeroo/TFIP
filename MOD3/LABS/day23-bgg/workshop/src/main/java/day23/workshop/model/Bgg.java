package day23.workshop.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class Bgg {
    private String name;
    private Double averageRating;
    private int numberOfReviews;

}
