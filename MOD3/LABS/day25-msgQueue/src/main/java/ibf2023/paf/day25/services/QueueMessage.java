package ibf2023.paf.day25.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class QueueMessage {
    

    @Autowired
    @Qualifier("myredis")
    private RedisTemplate<String, String> redisTemplate;

    public void pushToJsonQueue(String queueName, String jsonMessage) {
        try {
            // Sleep for 5 seconds before pushing to queue
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            // Optionally handle the interruption, e.g., log it or rethrow as a RuntimeException
            throw new RuntimeException("Thread interrupted", e);
        }
        redisTemplate.opsForList().leftPush(queueName, jsonMessage);
    }
}
