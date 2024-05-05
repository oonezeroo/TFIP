package ibf2024.assessment.paf.batch4;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import ibf2024.assessment.paf.batch4.repositories.BeerRepository;

@SpringBootApplication
public class Batch2Application implements CommandLineRunner{

	public static void main(String[] args) {
		SpringApplication.run(Batch2Application.class, args);
	}
	// @Autowired
	// BeerRepository repo;

	@Override
	public void run(String... args) throws Exception {
		// System.out.println(repo.getStyles());
		// System.out.println("::::::::" + repo.getBreweriesByBeer(31));
		// System.out.println(repo.getBeersFromBrewery(2) + "breweryyyyyyyy");
	}

}
