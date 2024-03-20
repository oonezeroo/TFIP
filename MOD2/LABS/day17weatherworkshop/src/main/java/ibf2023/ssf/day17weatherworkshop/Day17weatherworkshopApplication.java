package ibf2023.ssf.day17weatherworkshop;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import ibf2023.ssf.day17weatherworkshop.service.WeatherService;

@SpringBootApplication
public class Day17weatherworkshopApplication implements CommandLineRunner{


	@Autowired
	WeatherService weatherService;

	public static void main(String[] args) {
		SpringApplication.run(Day17weatherworkshopApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		// weatherService.search("Singapore");
		// System.exit(0);
	}

}
