package ibf2023.ssf.day17.service;

import java.io.StringReader;
import java.util.LinkedList;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import ibf2023.ssf.day17.model.GiphyImage;
import jakarta.json.Json;
import jakarta.json.JsonArray;
import jakarta.json.JsonObject;
import jakarta.json.JsonReader;
import jakarta.json.JsonValue;

@Service
public class GiphyService {

    public static final String SEARCH_URL = "https://api.giphy.com/v1/gifs/search";
    
    @Value("${giphy.key}")
    private String apiKey;
    
    public List<GiphyImage> search(String term){
        
        // build url to call

        // format: https://api.giphy.com/v1/gifs/search?api_key=QoPjviCkd89GEbOR25WwGjhG9o4Xoq6f&q=polar+bear&limit=25&offset=0&rating=g&lang=en&bundle=messaging_non_clips
        String url = UriComponentsBuilder.fromUriString(SEARCH_URL)
        .queryParam("api_key", apiKey)
        .queryParam("q", term)
        .queryParam("limit", 3).toUriString();

        System.out.println(">>>>" + url);


        // make get request
        RequestEntity<Void> req = RequestEntity.get(url).build();

        //make the call
        RestTemplate template = new RestTemplate();
        ResponseEntity<String> resp =  null;

        try {
            resp = template.exchange(req, String.class);;
        } catch (Exception e) {
            e.printStackTrace();
            return List.of();
        }

        
        
        System.out.printf("Status code: %d\n", resp.getStatusCode().value());
        //System.out.printf("Payload: %s\n", resp.getBody());


        List<GiphyImage> imageList = new LinkedList<>();
        // process the body
        JsonReader reader = Json.createReader(new StringReader(resp.getBody()));
        // result > json obj
        // data > array
        // element > obj
        // images > obj
        // fixwidth > obj
        // url > string
        JsonObject giphyResp = reader.readObject();
        JsonArray data = giphyResp.getJsonArray("data");
        for (int i = 0; i < data.size(); i++) {
            // convert element to json obj
            JsonObject elem = data.get(i).asJsonObject();
            JsonObject images = elem.getJsonObject("images");
            JsonObject fixedWidth = images.getJsonObject("fixed_width");
            String imgUrl = fixedWidth.getString("url");
            GiphyImage giphyImage = new GiphyImage(elem.getString("title"), imgUrl);
            imageList.add(giphyImage);

           
        }
        return imageList;
    }


}
