package ibf2023.ssf.day17weatherworkshop.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;

import ibf2023.ssf.day17weatherworkshop.model.Weather;
import ibf2023.ssf.day17weatherworkshop.service.WeatherService;
import ibf2023.ssf.day17weatherworkshop.service.httpbinService;
import jakarta.json.Json;
import jakarta.json.JsonObject;

@Controller
@RequestMapping
public class WeatherController {

    @Autowired
    private httpbinService httpbinService;
    private WeatherService weatherService;

    @GetMapping("/get")
    public ModelAndView getWeatherInfo(@RequestParam String q) throws JsonMappingException, JsonProcessingException{
        List<Weather> result = weatherService.getWeather(q);
        ModelAndView mav = new ModelAndView("result");
        mav.setStatus(HttpStatusCode.valueOf(200));
        mav.addObject("q", q);
        mav.addObject("weather", result);
        return mav;
    }


    // httpbin test if 200 means alive
        @GetMapping("/health")
    @ResponseBody
    public ResponseEntity<String> getHealth(){
        JsonObject j = Json.createObjectBuilder().build();
        if (httpbinService.isAlive()){


            return ResponseEntity.ok(j.toString());
        }

        return ResponseEntity.status(400).body(j.toString());
        //CMD way to test :::: curl http://localhost:8080/health  this will return empty jsonobject
        // echo $?
        // we need ask docker to periodically run curl for us
        // curl must be in the container
        
    }
   // httpbin test if 200 means alive
   @GetMapping("/health")
   @ResponseBody
   public ResponseEntity<String> getHealth(){
       JsonObject j = Json.createObjectBuilder().build();
       if (httpbinService.isAlive()){


           return ResponseEntity.ok(j.toString());
       }

       return ResponseEntity.status(400).body(j.toString());
       //CMD way to test :::: curl http://localhost:8080/health  this will return empty jsonobject
       // echo $?
       // we need ask docker to periodically run curl for us
       // curl must be in the container
       
   }

    
}
