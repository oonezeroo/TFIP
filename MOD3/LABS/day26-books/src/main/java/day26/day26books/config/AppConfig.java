package day26.day26books.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.data.mongodb.core.MongoTemplate;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;

import day26.day26books.Constants;

@Configuration
public class AppConfig {
    @Value("${mongo.url}")
    private String mongoUrl;
 
    @Bean
    public MongoTemplate createMongoTemplate() {
       MongoClient client = MongoClients.create(mongoUrl);
       return new MongoTemplate(client, Constants.SHOW_DB);
    }
}
