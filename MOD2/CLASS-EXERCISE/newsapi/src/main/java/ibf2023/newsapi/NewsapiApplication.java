package ibf2023.newsapi;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import ibf2023.newsapi.service.NewsService;

@SpringBootApplication
public class NewsapiApplication implements CommandLineRunner{


	@Autowired
	NewsService newsService;

	public static void main(String[] args) {
		SpringApplication.run(NewsapiApplication.class, args);
	}


	

	@Override
	public void run(String... args) throws Exception {
		newsService.search("bitcoin");
	}

}
