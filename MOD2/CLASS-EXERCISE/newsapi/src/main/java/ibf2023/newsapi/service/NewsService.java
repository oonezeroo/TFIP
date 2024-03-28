package ibf2023.newsapi.service;

import java.io.StringReader;
import java.util.LinkedList;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import org.springframework.web.util.UriComponentsBuilder;



import ibf2023.newsapi.model.News;
import jakarta.json.Json;

import jakarta.json.JsonObject;
import jakarta.json.JsonReader;


@Service
public class NewsService {
    

    private static final String SEARCH_URL = "https://newsapi.org/v2/everything";

    @Value("${newsapi.key}")
    private String apiKey;

    public List<News> search(String term){
        

        // GET https://newsapi.org/v2/everything?q=bitcoin&apiKey=9793427cce394781a751ad982ba39028

        String url = UriComponentsBuilder.fromUriString(SEARCH_URL)
                                         .queryParam("q", term)
                                         .queryParam("pageSize", 3)
                                         .toUriString();
        System.out.println("my api url " + url);
        RequestEntity<Void> req = RequestEntity.get(url).header("X-Api-Key", apiKey).build();
        

        RestTemplate template = new RestTemplate();
        ResponseEntity<String> resp = null;

        try {
            resp = template.exchange(req, String.class);
        } catch (Exception e) {
            e.printStackTrace();
            return List.of();
        }
        System.out.println("response from newsapi ::: " + resp.getBody());


        List<News> listOfNews = new LinkedList<>();

        JsonReader reader = Json.createReader(new StringReader(resp.getBody()));
        JsonObject data = reader.readObject();
        List<News> arr = data.getJsonArray("articles").stream()
                                                           .map(value -> value.asJsonObject())
                                                           .map(j -> 
                                                                new News(j.getString("url"), 
                                                                j.getString("urlToImage"), 
                                                                j.getString("title"), 
                                                                j.getString("publishedAt")))
                                                                .toList();

        System.out.println(arr.toString());
        News newssss = arr.get(0);
        System.out.println(newssss.urlToImage());

        return listOfNews;
    }
}
