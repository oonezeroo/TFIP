package sg.edu.nus.iss.ibfb4ssfassessment.Repo;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.redis.core.HashOperations;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Repository;

import sg.edu.nus.iss.ibfb4ssfassessment.util.Util;

@Repository
public class DataRepo {

    @Autowired
    @Qualifier(Util.REDIS_ONE)
    RedisTemplate<String, String> template;
    HashOperations<String, String, String> hashOps;


      public void saveMovie(String id, String movieJsonstring){
        hashOps = template.opsForHash();
        hashOps.putIfAbsent(Util.DATABASE_KEY, id, movieJsonstring);

    }

    public Long getNumberOfMovies(){
        hashOps = template.opsForHash();
        return hashOps.size(Util.DATABASE_KEY);
    }

    public Map<String, String> getAll(){
        hashOps = template.opsForHash();
        return hashOps.entries(Util.DATABASE_KEY);
    }

    public String getMovieById(String id) {
        hashOps = template.opsForHash();
        return hashOps.get(Util.DATABASE_KEY, id);
    }


    public void updateMovieCount(String id, String updatedMovie){
        hashOps = template.opsForHash();
        hashOps.put(Util.DATABASE_KEY, id, updatedMovie);
    }

}
