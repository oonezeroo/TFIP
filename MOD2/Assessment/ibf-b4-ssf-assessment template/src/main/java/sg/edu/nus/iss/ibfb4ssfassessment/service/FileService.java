package sg.edu.nus.iss.ibfb4ssfassessment.service;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.StringReader;
import java.util.Date;

import java.util.List;


import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import jakarta.json.Json;
import jakarta.json.JsonObject;
import jakarta.json.JsonReader;

import sg.edu.nus.iss.ibfb4ssfassessment.model.Movie;

import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;




@Service
public record FileService() {

   

    // TODO: Task 1
    public List<Movie> readFile(String fileName) throws IOException {
        Resource resource = new ClassPathResource(fileName);
        InputStream is = resource.getInputStream();
        BufferedReader br = new BufferedReader(new InputStreamReader(is));
        StringBuilder sb = new StringBuilder();
        String line = "";
        while ((line = br.readLine()) != null) {
            sb.append(line);
        }
        br.close();
        String jsonFile = sb.toString();

        JsonReader jsonReader = Json.createReader(new StringReader(jsonFile));
        List<Movie> listOfMovies = jsonReader.readArray().stream()
                                                         .map(v -> v.asJsonObject())
                                                         .map(v -> {
                                                            Movie movie = new Movie();
                                                            movie = praseToMovie(v.toString());
                                                            return movie;
                                                         }).toList();


        return listOfMovies;

    }


    public Movie praseToMovie(String movieJsonString){
        JsonReader reader = Json.createReader(new StringReader(movieJsonString));
        JsonObject jsonObject = reader.readObject();
        Movie movie = new Movie();

        Integer movieId = jsonObject.getInt("Id");
        String title = jsonObject.getString("Title");
        String year = jsonObject.getString("Year");
        String rated = jsonObject.getString("Rated");
        Long longReleased = jsonObject.getJsonNumber("Released").longValue();
        Date releasedDate = new Date(longReleased);
        String runtime = jsonObject.getString("Runtime");
        String genre = jsonObject.getString("Genre");
        String director = jsonObject.getString("Director");
        Double rating = jsonObject.getJsonNumber("Rating").doubleValue();
        Integer count = jsonObject.getJsonNumber("Count").intValue();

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
