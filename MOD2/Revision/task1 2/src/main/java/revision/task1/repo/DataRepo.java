package revision.task1.repo;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.redis.core.HashOperations;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Repository;


import revision.task1.util.Util;

@Repository
public class DataRepo {

    @Autowired
    @Qualifier(Util.REDIS_ONE)
    RedisTemplate<String, String> template;
    HashOperations<String, String, String> hashOps;

  

    public void saveProduct(String id, String productJsonstring){
        hashOps = template.opsForHash();
        hashOps.putIfAbsent(Util.DATABASE_KEY, id, productJsonstring);

    }

    public Map<String, String> getAll(){
        hashOps = template.opsForHash();
        return hashOps.entries(Util.DATABASE_KEY);
    }

    public String getById(String id) {
        hashOps = template.opsForHash();
        return hashOps.get(Util.DATABASE_KEY, id);
    }


    public void deleteById(String id){
        hashOps = template.opsForHash();
        hashOps.delete(Util.DATABASE_KEY, id);
    }

    public void saveBuy(String id, String updatedProduct){
        hashOps = template.opsForHash();
        hashOps.put(Util.DATABASE_KEY, id, updatedProduct);
    }



}
