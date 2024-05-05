package paf.mockassessment;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import paf.mockassessment.repo.RestaurantRepo;

@SpringBootApplication
public class MockAssessmentApplication implements CommandLineRunner{

	public static void main(String[] args) {
		SpringApplication.run(MockAssessmentApplication.class, args);
	}

	@Autowired
	private RestaurantRepo repo;

	@Override
	public void run(String... args) throws Exception {
		System.out.println(repo.getAllcuisines() + " resultssss");
	}

}
