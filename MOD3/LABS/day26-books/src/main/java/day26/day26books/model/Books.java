package day26.day26books.model;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Books {
   
    private Integer id;
    private String title;
    private String authors;
    private Double averageRating;
    private String language;
    private Integer numPages; 
    private Integer ratingsCount;
    private Integer reviewCount;
    private String publicationDate;
    private String publisher;

}
