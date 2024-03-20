package ibf2023.ssf.day17weatherworkshop.repo;

import java.util.concurrent.TimeUnit;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.redis.core.HashOperations;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Repository;

import ibf2023.ssf.day17weatherworkshop.util.Util;

@Repository
public class WeatherRepo {
    @Autowired
    @Qualifier(Util.REDIS_ONE)
    RedisTemplate<String, String> template;
    HashOperations<String, String, String> hashOps;

    public void saveWeather(String city, String weather){
        hashOps = template.opsForHash();
        hashOps.putIfAbsent(Util.DATABASE_KEY_HASH, city, weather);
        template.expire(Util.DATABASE_KEY_HASH, 1, TimeUnit.MINUTES);
    }


    public String getWeather(String city){
        hashOps = template.opsForHash();
        return hashOps.get(Util.DATABASE_KEY_HASH, city);
    }

}
