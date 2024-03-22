package ibf2023.ssf.day17weatherworkshop;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.redis.core.RedisTemplate;

import ibf2023.ssf.day17weatherworkshop.config.AppConfig;
import ibf2023.ssf.day17weatherworkshop.service.WeatherService;
import ibf2023.ssf.day17weatherworkshop.util.Util;

@SpringBootApplication
public class Day17weatherworkshopApplication implements CommandLineRunner{


	@Autowired
	WeatherService weatherService;

	@Autowired
	@Qualifier(Util.REDIS_ONE) // springboot got a default redisbean, so must name the bean for own redisconfig
	private RedisTemplate<String, String> template;
	
	public static void main(String[] args) {
		SpringApplication.run(Day17weatherworkshopApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		// weatherService.search("Singapore");
		// System.exit(0);
	}

}
