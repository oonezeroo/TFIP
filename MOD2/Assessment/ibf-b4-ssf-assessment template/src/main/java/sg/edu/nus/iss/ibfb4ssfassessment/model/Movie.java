package sg.edu.nus.iss.ibfb4ssfassessment.model;

import java.util.Date;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class Movie {

    private Integer movieId;
    private String title;
    private String year;
    private String rated;
    private Date releasedDate;
    private String runTime;
    private String genre;
    private String director;
    private Double rating;
    // private Date formattedReleasedDate;
    private Integer count;
    
    
    public Movie() {
    }


    


    public Movie(Integer movieId, String title, String year, String rated, Date releasedDate, String runTime,
            String genre, String director, Double rating, Integer count) {
        this.movieId = movieId;
        this.title = title;
        this.year = year;
        this.rated = rated;
        this.releasedDate = releasedDate;
        this.runTime = runTime;
        this.genre = genre;
        this.director = director;
        this.rating = rating;
        this.count = count;
    }




    

    public Integer getMovieId() {
        return movieId;
    }





    public void setMovieId(Integer movieId) {
        this.movieId = movieId;
    }





    public String getTitle() {
        return title;
    }





    public void setTitle(String title) {
        this.title = title;
    }





    public String getYear() {
        return year;
    }





    public void setYear(String year) {
        this.year = year;
    }





    public String getRated() {
        return rated;
    }





    public void setRated(String rated) {
        this.rated = rated;
    }





    public Date getReleasedDate() {
        return releasedDate;
    }





    public void setReleasedDate(Date releasedDate) {
        this.releasedDate = releasedDate;
    }





    public String getRunTime() {
        return runTime;
    }





    public void setRunTime(String runTime) {
        this.runTime = runTime;
    }





    public String getGenre() {
        return genre;
    }





    public void setGenre(String genre) {
        this.genre = genre;
    }





    public String getDirector() {
        return director;
    }





    public void setDirector(String director) {
        this.director = director;
    }





    public Double getRating() {
        return rating;
    }





    public void setRating(Double rating) {
        this.rating = rating;
    }





    public Integer getCount() {
        return count;
    }





    public void setCount(Integer count) {
        this.count = count;
    }





    @Override
    public String toString() {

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
    

    
    
    
    


