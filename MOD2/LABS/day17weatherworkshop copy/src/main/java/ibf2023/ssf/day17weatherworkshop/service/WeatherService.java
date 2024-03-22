package ibf2023.ssf.day17weatherworkshop.service;

import java.io.StringReader;
import java.util.LinkedList;
import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import ibf2023.ssf.day17weatherworkshop.model.Weather;
import ibf2023.ssf.day17weatherworkshop.repo.WeatherRepo;
import jakarta.json.Json;
import jakarta.json.JsonObject;
import jakarta.json.JsonReader;
import jakarta.json.JsonValue;

@Service
public class WeatherService {


    @Optional<List<Weather>> opt = weatherRepo.get(city){
        if (opt.isPresent()){
            return opt.get();
        }
    }

    // ================ get weather from redis if present else search from api ================================
    @Autowired
    WeatherRepo weatherRepo;

    public List<Weather> getWeather(String city) throws JsonMappingException, JsonProcessingException {

        ObjectMapper mapper = new ObjectMapper();
        if (weatherRepo.getWeather(city) != null) {
            System.err.println("Yayyyy data coming from DB insteaddddddddd  " + weatherRepo.getWeather(city));
            Weather weather = mapper.readValue(weatherRepo.getWeather(city), Weather.class);
            List<Weather> weatherList = new LinkedList<>();
            weatherList.add(weather);
            return weatherList;
        } else {
            return search(city);
        }
    }

    public static final String SEARCH_URL = "https://api.openweathermap.org/data/2.5/weather";

    @Value("${api.key}")
    private String apiKey;

    public List<Weather> search(String city) throws JsonProcessingException {

        // build url
        // format:
        // https://api.openweathermap.org/data/2.5/weather?lat={lat}&lon={lon}&appid={API
        // key}
        String url = UriComponentsBuilder
                .fromUriString(SEARCH_URL)
                .queryParam("q", city.replaceAll(" ", "+"))
                .queryParam("appid", apiKey)
                .toUriString();

        System.out.println("My api is callinggggggggggggg " + url);

        // make request
        RequestEntity<Void> req = RequestEntity
                .get(url)
                .accept(MediaType.APPLICATION_JSON)
                .build();

        // make call

        ResponseEntity<String> resp;

        try {
            RestTemplate template = new RestTemplate();
            resp = template.exchange(req, String.class);
        } catch (Exception e) {
            e.printStackTrace();
            return List.of();
        }

        // System.out.println("Status codeeeeeeee: \n" + resp.getStatusCode().value());
        // System.out.printf("Payloadddddddddddd: %s\n", resp.getBody());

        List<Weather> weatherList = new LinkedList<>();

        JsonReader reader = Json.createReader(new StringReader(resp.getBody()));

        JsonObject data = reader.readObject();

        String main = "";
        String description = "";
        String icon = "";
        for (JsonValue weather : data.getJsonArray("weather")) {
            JsonObject weatherObject = (JsonObject) weather;
            main = weatherObject.getString("main").replaceAll("\"", "");
            description = weatherObject.getString("description").replaceAll("\"", "");
            icon = ("https://openweathermap.org/img/wn/").concat(weatherObject.getString("icon").replaceAll("\"", ""))
                    .concat("@2x.png");
        }

        JsonObject mainObj = data.getJsonObject("main");
        String temp = String.format("%.1f", mainObj.getJsonNumber("temp").doubleValue() - 273.15);

        int id = data.getInt("id");
        String name = data.getString("name").replaceAll("\"", "");

        weatherList.add(new Weather(main, description, icon, temp, id, name));

        // JsonObject weatherResp = reader.readObject();
        // String main = "";
        // String description = "";
        // String icon = "";
        // JsonArray weather = null;
        // for (Map.Entry<String, JsonValue> elem : weatherResp.entrySet()) {
        // weather = (JsonArray) weatherResp.get("weather");
        // }
        // JsonObject weatherDatas = null;
        // for (JsonValue weatherData : weather) {
        // weatherDatas = (JsonObject) weatherData;
        // }
        // for (int i = 0; i < weatherDatas.size(); i++) {
        // main = (weatherDatas.get("main").toString()).replaceAll("\"", "");
        // description = (weatherDatas.get("description").toString()).replaceAll("\"",
        // "");
        // icon = (weatherDatas.get("icon").toString()).replaceAll("\"", "");
        // }
        // Double tempKel = 0.0;
        // String temp = "";
        // JsonObject mainTempData = (JsonObject) weatherResp.get("main");
        // for (Map.Entry<String, JsonValue> tempData : mainTempData.entrySet()) {
        // tempKel = Double.parseDouble(mainTempData.get("temp").toString()) - 273.15;
        // temp = tempKel.toString();
        // }
        // String cityName = weatherResp.get("name").toString();
        // Weather allWeatherData = new Weather(main, description, icon, temp);
        // weatherList.add(allWeatherData);
        System.out.println("\nmy data from apiiiiiiiiiiii " + weatherList.toString());
        addWeather(city, weatherList.getFirst());
        return weatherList;

    }

    // ========================= save weather to redis
    // ================================

    public void addWeather(String city, Weather weather) throws JsonProcessingException {
        ObjectMapper objectMapper = new ObjectMapper();
        String weatherJson = objectMapper.writeValueAsString(weather);
        System.out.println("\n>>>>Turning java obj into stringggggggg " + weather);
        weatherRepo.saveWeather(city, weatherJson);
        System.out.println("weather saved to redissssssss!");
    }

}