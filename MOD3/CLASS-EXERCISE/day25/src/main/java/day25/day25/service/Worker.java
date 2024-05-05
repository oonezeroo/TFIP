package day25.day25.service;

import org.springframework.data.redis.core.RedisTemplate;

public class Worker implements Runnable{
    private final RedisTemplate<String, String> template;

    
}
