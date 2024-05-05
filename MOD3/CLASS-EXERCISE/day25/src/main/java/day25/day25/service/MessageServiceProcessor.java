package day25.day25.service;

import java.time.Duration;
import java.util.Optional;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.ListOperations;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class MessageServiceProcessor {

    @Autowired
    private RedisTemplate<String, String> template;

    @Async // creates a thread
    public void start(){
        Runnable worker = () -> {
            
            ListOperations<String, String> listOps = template.opsForList();

            while (true) 
                try {
                    System.out.println("*** queueing");
                    Optional<String> opt = Optional.ofNullable(listOps.rightPop("myqueue", Duration.ofSeconds(30)));
                    if (opt.isEmpty()) {
                        continue;
                    String payload = opt.get();
                    System.out.printf("process date.....", payload);
                    }
                } catch (Exception e) {
                    // TODO: handle exception
                    System.err.printf(">>>exp: ", e.getMessage());
                }
            
            

        };

        ExecutorService thrPool = Executor.newFixedThreadPool(1);
        thrPool.submit(worker);
    }
}
