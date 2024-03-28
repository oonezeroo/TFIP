package revision.productlist;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.redis.core.HashOperations;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class DataRepo {

    @Autowired
    @Qualifier(Utils.REDIS_ONE)
    RedisTemplate<String, String> template;
    HashOperations<String, String, String> hashOps;

    public void addNew(String hkey, String hvalue) {
        hashOps = template.opsForHash();
        hashOps.putIfAbsent(Utils.DATABASE_KEY, hkey, hvalue);

    }

    public Map<String, String> getAll() {
        hashOps = template.opsForHash();
        return hashOps.entries(Utils.DATABASE_KEY);
    }

    public String getById(String hkey) {
        hashOps = template.opsForHash();
        return hashOps.get(Utils.DATABASE_KEY, hkey);
    }

    public void deleteById(String hkey) {
        hashOps = template.opsForHash();
        hashOps.delete(Utils.DATABASE_KEY, hkey);
    }

    public void update(String hkey, String hvalue) {
        hashOps = template.opsForHash();
        hashOps.put(Utils.DATABASE_KEY, hkey, hvalue);
    }
}
