package ibf2023.ssf.day17weatherworkshop.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.servlet.ModelAndView;

import ibf2023.ssf.day17weatherworkshop.model.Weather;

@Service
public class httpbinService {

    @Autowired
    private WeatherService weatherService;

    // check if healthy, if alive, day18 slide 8 liveness probe
    @GetMapping("/weather")
    public boolean isAlive() {
        // check if got network acccess
        RequestEntity<Void> req = RequestEntity.get("https://httpbin.org/get").build();

        try {
            RestTemplate template = new RestTemplate();
            template.exchange(req, String.class);
            return true;
        } catch (Exception e) {
            return false;
        }

    }




}
