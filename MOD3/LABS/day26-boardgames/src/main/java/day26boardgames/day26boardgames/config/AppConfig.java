package day26boardgames.day26boardgames.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.core.MongoTemplate;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;

import day26boardgames.day26boardgames.Util.Util;

@Configuration
public class AppConfig {
        
    @Value("${mongo.url}")
    private String mongoUrl;

    @Bean
    public MongoTemplate createMongoTemplate(){
        MongoClient client = MongoClients.create(mongoUrl);
        return new MongoTemplate(client, Util.DATABASE_NAME);
    }
}
