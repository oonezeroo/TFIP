package ibf2023.ssf.day17weatherworkshop.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;

import ibf2023.ssf.day17weatherworkshop.model.Weather;
import ibf2023.ssf.day17weatherworkshop.service.WeatherService;


@Controller
@RequestMapping
public class WeatherController {

    @Autowired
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


 


    
}
