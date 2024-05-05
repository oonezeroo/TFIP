package ibf2022.batch2.paf.server.services;

import java.io.StringReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import ibf2022.batch2.paf.server.models.Comment;
import ibf2022.batch2.paf.server.models.Restaurant;
import ibf2022.batch2.paf.server.repositories.RestaurantRepository;
import jakarta.json.Json;
import jakarta.json.JsonArray;
import jakarta.json.JsonReader;
import jakarta.json.JsonString;
import jakarta.json.JsonValue;

@Service
public class RestaurantService {

	@Autowired
	private RestaurantRepository restaurantRepository;

	// @Value("${myapi.val1}")
   	// private String appId;

	// TODO: Task 2
	// Do not change the method's signature
	// Fetch cuisines from the database
    public List<String> getCuisines() {
        // Fetch cuisines from the repository
        List<String> cuisines = restaurantRepository.getCuisines();

        // Modify the cuisines if needed
        return cuisines.stream()
                .map(s -> s.replaceAll("/", "_"))
                .sorted()
                .collect(Collectors.toList());
    }

    // Fetch cuisines from an external API
    public List<String> fetchCuisinesFromMyRestAPI() {
        RestTemplate restTemplate = new RestTemplate();

		RequestEntity<Void> req = RequestEntity
            .get("http://localhost:8080/api/cuisines")
            .accept(MediaType.APPLICATION_JSON)
            .build();

        ResponseEntity<String> response = restTemplate.exchange(req,String.class);

        if (response.getStatusCode() == HttpStatus.OK) {
            // Parse the response and extract cuisines
            JsonReader reader = Json.createReader(new StringReader(response.getBody()));
			JsonArray jsonArray = reader.readArray();
			List<String> cuisines = new ArrayList<>();
			for (JsonValue value : jsonArray) {
				String cuisine = ((JsonString) value).getString();
				cuisines.add(cuisine);
			}
			return cuisines;
        } else {
            // Handle error
            return Collections.emptyList();
        }
    }

	// TODO: Task 3 
	// Do not change the method's signature
	public List<Restaurant> getRestaurantsByCuisine(String cuisine) {
		List<Restaurant> restaurants = restaurantRepository.getRestaurantsByCuisine(cuisine);
		// Sort in Mongo query instead
		// restaurants.sort(Comparator.comparing(restaurant -> restaurant.getName()));
		return restaurants;
	}

	// TODO: Task 4 
	// Do not change the method's signature
	public Optional<Restaurant> getRestaurantById(String id) {
		return restaurantRepository.getRestaurantById(id);
	}

	// TODO: Task 5 
	// Do not change the method's signature
	public void postRestaurantComment(Comment comment) {
		restaurantRepository.insertRestaurantComment(comment);
	}
}
