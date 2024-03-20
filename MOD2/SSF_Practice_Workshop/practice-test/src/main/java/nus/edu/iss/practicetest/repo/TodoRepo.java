package nus.edu.iss.practicetest.repo;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.redis.core.HashOperations;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Repository;

import nus.edu.iss.practicetest.utils.Util;

@Repository
public class TodoRepo {
    
    @Autowired
    @Qualifier(Util.REDIS_ONE)
    RedisTemplate<String, String> template;
    HashOperations<String, String, String> hashOps;

    // get entire list from redis
    public Map<String, String> getEntireList(){
        hashOps = template.opsForHash();
        return hashOps.entries(Util.DATABASE_KEY_HASHJSON);
    }


    // add  and save one todo object in jsonstring format to redis
    public void saveTodo(String id, String todo){
        hashOps = template.opsForHash();
        hashOps.putIfAbsent(Util.DATABASE_KEY_HASHJSON, id, todo);
    }


}
