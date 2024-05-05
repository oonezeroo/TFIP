package paf.mockassessment.controller;

import java.io.StringReader;
import java.net.URI;
import java.net.URISyntaxException;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.client.RestTemplate;

import jakarta.json.Json;
import jakarta.json.JsonArray;
import jakarta.json.JsonReader;


@Controller
@RequestMapping
public class RestaurantController {

  @Value("${restful.endpoint}")
  private String url;
    

    @GetMapping("/cuisine")
    public String getAllCuisine(Model model) throws URISyntaxException{
        RestTemplate restTemplate = new RestTemplate();
        
        
        RequestEntity<Void> req = RequestEntity.get(url).build();
        ResponseEntity<String> response = restTemplate.exchange(req, String.class);
        String json = response.getBody();
        System.out.println("jsonnnnn:" + json);
        JsonReader reader = Json.createReader(new StringReader(json));
        JsonArray arr = (reader.readObject()).getJsonArray("cuisine");
        System.out.println(arr.toString() + "yessss");
        model.addAttribute("cuisine", arr);
        return "home";
    }

}
