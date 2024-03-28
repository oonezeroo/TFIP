package sg.edu.nus.iss.ibfb4ssfassessment.service;

import java.io.StringReader;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.json.Json;
import jakarta.json.JsonObject;
import jakarta.json.JsonReader;
import sg.edu.nus.iss.ibfb4ssfassessment.Repo.DataRepo;
import sg.edu.nus.iss.ibfb4ssfassessment.model.Movie;


@Service
public class DatabaseService {

    @Autowired
    DataRepo dataRepo;

    // TODO: Task 2 (Save to Redis Map)
    public void saveRecord(Movie movie) {
        dataRepo.saveMovie(movie.getMovieId().toString(), movie.toString());
    }

    // // TODO: Task 3 (Map or List - comment where necesary)
    public long getNumberOfEvents() {
        return dataRepo.getNumberOfMovies();
    }

    // public Movie getMovie(Integer index) {
    //     return repo.getMovie(index);
    // }

    // TODO: Task 4 (Map)
    public Movie getMovieById(Integer movieId) {
        System.out.println(movieId + "movieiddddd");
        Movie movieJsonById = praseToMovie(dataRepo.getMovieById(String.valueOf(movieId)));
        
        return movieJsonById;
    }

    // // TODO: Task 5
    public List<Movie> getAllMovies() {
        Map<String, String> allMoviesRaw = dataRepo.getAll();
        List<Movie> allMovies = new LinkedList<>();
        for (Map.Entry<String, String> movie : allMoviesRaw.entrySet()) {
            String movieJsonString = movie.getValue();
            allMovies.add(praseToMovie(movieJsonString));
        }
        
        return allMovies;
    }


    public void buyMovieById(String id){
        Movie movieToBuy = getMovieById(Integer.valueOf(id));
        System.out.println("\n\n" + movieToBuy.toString() + " movie to buyyyyyyyyyyy");
        movieToBuy.setCount(movieToBuy.getCount() + 1);
        String updatedMovieCount = movieToBuy.toString();
        dataRepo.updateMovieCount(id, updatedMovieCount);
        System.out.println("buy movie successfully");
    }

    




    public Movie praseToMovie(String movieJsonString){
        JsonReader reader = Json.createReader(new StringReader(movieJsonString));
        JsonObject jsonObject = reader.readObject();
        Movie movie = new Movie();

        Integer movieId = jsonObject.getInt("movieId");
        String title = jsonObject.getString("title");
        String year = jsonObject.getString("year");
        String rated = jsonObject.getString("rated");
        Long longReleased = jsonObject.getJsonNumber("releasedDate").longValue();
        Date releasedDate = new Date(longReleased);
        String runtime = jsonObject.getString("runTime");
        String genre = jsonObject.getString("genre");
        String director = jsonObject.getString("director");
        Double rating = jsonObject.getJsonNumber("rating").doubleValue();
        Integer count = jsonObject.getJsonNumber("count").intValue();

        movie.setMovieId(movieId);
        movie.setTitle(title);
        movie.setYear(year);
        movie.setRated(rated);
        movie.setReleasedDate(releasedDate);
        movie.setRunTime(runtime);
        movie.setGenre(genre);
        movie.setDirector(director);
        movie.setRating(rating);
        movie.setCount(count);

        return movie;
    }

    
}
