package ibf2023.ssf.day17weatherworkshop.repo;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Repository;

import ibf2023.ssf.day17weatherworkshop.util.Util;

@Repository
public class WeatherRepo {
    @Autowired
    @Qualifier(Util.REDIS_ONE)
    RedisTemplate<String, String> template;

    public void saveWeather(String city, String weather){
        template.opsForList().leftPush(city, weather);
        template.expire(city, 30, TimeUnit.MINUTES);
    }


    public List<String> getWeather(String city){
        return template.opsForList().range(city, 0, -1);
    }

}
