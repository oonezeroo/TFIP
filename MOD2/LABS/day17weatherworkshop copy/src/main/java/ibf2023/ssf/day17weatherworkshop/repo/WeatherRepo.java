package ibf2023.ssf.day17weatherworkshop.repo;

import java.io.StringReader;
import java.time.Duration;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.TimeUnit;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.redis.core.HashOperations;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.stereotype.Repository;

import ibf2023.ssf.day17weatherworkshop.config.AppConfig;
import ibf2023.ssf.day17weatherworkshop.model.Weather;
import jakarta.json.Json;
import jakarta.json.JsonArray;
import jakarta.json.JsonArrayBuilder;
import jakarta.json.JsonObject;
import jakarta.json.JsonReader;

@Repository
public class WeatherRepo {

    @Autowired
    @Qualifier(AppConfig.REDIS_BEAN)
    private RedisTemplate<String, String> template;

    // How are we going to store the data in Redis?
    // <String, String>
    // StringCityAsKey, List<Weather>AsString



    // make sure citykeyname is normalized
    private String normalizerKey(String city){
        return city.trim().replaceAll("\\s+", "").toLowerCase();
    }


    // create & build JsonArray, store weather obj inside, set value(save) in Redis
    public void cache(String city, List<Weather> weather){
        String _key = normalizerKey(city);
        JsonArrayBuilder arrBuilder = Json.createArrayBuilder();
        for (Weather w : weather) {
            arrBuilder.add(toJson(w));
        }
        ValueOperations<String, String> ops = template.opsForValue();
        ops.set(_key, arrBuilder.build().toString(), Duration.ofMinutes(30));

    }

    private Weather jsontoWeather(JsonObject j){
        return new Weather(j.getString("main"), j.getString("description"), j.getString("icon"));
    }

    private List<Weather> toWeather(String str){
        JsonReader reader = Json.createReader(new StringReader(str));
        JsonArray arr = reader.readArray();
        List<Weather> weather = new LinkedList<>();
        
        return weather;
    }


    public Optional<List<Weather>> get(String city){
        ValueOperations<String, String> ops = template.opsForValue();
        String _key = normalizerKey(city);
        String _value = ops.get(_key);
        if (_value == null) {
            return Optional.empty();
        }
        return Optional.of(toWeather(_value));
    }


    


    private String toJson(Weather weather){
        return Json.createObjectBuilder().add("main", weather.main()).add("description", weather.description()).add("icon", weather.icon()).build().toString();
    }


}
