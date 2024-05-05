package day26.day26;

import java.util.List;

import org.bson.Document;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import day26.day26.repo.TVShowsRepo;

@SpringBootApplication
public class Day26Application implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(Day26Application.class, args);
	}

	@Autowired
	private TVShowsRepo repo;

	@Override
	public void run(String... args) throws Exception {

		System.out.println("testing");

		for (Document doc : repo.findShowsByName("and")) {
			String name = doc.getString("name");
			List<String> genres = doc.getList("genres", String.class);

			System.out.printf("name: %s \ngenres: %s\n", name, genres);

		}

		// System.out.printf("Number of english shows: %d\n",
		// tvShowRepo.countShowsByLanguage("english"));
		// System.out.printf("Types of Shows with Avg Rating gte 7: %s\n",
		// repo.getTypesByRating(7));
		System.exit(0);
	}
}