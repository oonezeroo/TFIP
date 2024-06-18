package ibf2023.csf.day36.giphy.service;

import java.io.StringReader;
import java.util.LinkedList;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import ibf2023.csf.day36.giphy.models.Giphy;
import jakarta.json.Json;
import jakarta.json.JsonArray;
import jakarta.json.JsonObject;
import jakarta.json.JsonReader;

@Service
public class GiphyService {
    
    @Value("${giphy.key}")
    private String giphyKey;

    public static final String SEARCH_URL = "https://api.giphy.com/v1/gifs/search";

    public List<String> search(String term, int limit) {
String url = UriComponentsBuilder
         .fromUriString(SEARCH_URL)
         .queryParam("api_key", giphyKey)
         .queryParam("q", term.replaceAll(" ", "+"))
         .queryParam("limit", limit)
         .toUriString();

      System.out.printf(">>> url %s\n", url);

      // Make the GET request 
      RequestEntity<Void> req = RequestEntity.get(url).build();

      // Make the call
      RestTemplate template = new RestTemplate();
      ResponseEntity<String> resp = null;

      try {
         resp = template.exchange(req, String.class);
      } catch (Exception ex) {
         ex.printStackTrace();
         return List.of();
      }

      System.out.printf("Status code: %d\n", resp.getStatusCode().value());

      List<Giphy> imgList = new LinkedList<>();


    //     JsonReader reader = Json.createReader(new StringReader(resp.getBody()));
    //   JsonObject giphyResp = reader.readObject();
    //   JsonArray data = giphyResp.getJsonArray("data");
    //   for (int i = 0; i < data.size(); i++) {
    //      // Convert the element to Json object
    //      JsonObject elem = data.get(i).asJsonObject();
    //      JsonObject images = elem.getJsonObject("images");
    //      JsonObject fixedWidth = images.getJsonObject("downsized_medium");
    //      String imgUrl = fixedWidth.getString("url");

    //      Giphy giphyImage = new Giphy(elem.getString("title"), imgUrl);
    //      imgList.add(giphyImage);
    //   }

    //   return imgList;

    JsonReader reader = Json.createReader(new StringReader(resp.getBody()));
    JsonObject payload = reader.readObject();
    return payload.getJsonArray("data").stream()
                        .map(item -> item.asJsonObject())
                        .map(json-> json.getJsonObject("images").getJsonObject("downsized_medium").getString("url"))
        .toList();

}

}
