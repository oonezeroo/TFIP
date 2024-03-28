package ibf2023.redis.repo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Repository;

import ibf2023.redis.config.Redisconfig;

@Repository
public class Contacts {
    

    @Autowired
    @Qualifier()
    Redisconfig redisconfig;
}
