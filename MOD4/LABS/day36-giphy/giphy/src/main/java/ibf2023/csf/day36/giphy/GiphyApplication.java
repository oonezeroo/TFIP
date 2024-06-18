package ibf2023.csf.day36.giphy;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import ibf2023.csf.day36.giphy.GiphyController.GiphyController;
import ibf2023.csf.day36.giphy.service.GiphyService;

@SpringBootApplication
public class GiphyApplication implements CommandLineRunner{

	public static void main(String[] args) {
		SpringApplication.run(GiphyApplication.class, args);
	}

	@Autowired
	private GiphyService service;
	@Autowired 
	private GiphyController controller;


	@Override
	public void run(String... args) throws Exception {
		// System.err.println(">>>> serviceee: " + service.search("polarbear", 5));
		System.err.println(">>>> controller: " + controller.search("polarbear", 5));

	}

}
