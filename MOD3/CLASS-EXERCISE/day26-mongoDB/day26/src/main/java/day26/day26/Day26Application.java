package day26.day26;

import java.util.List;

import org.bson.Document;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import day26.day26.repo.TVShowRepo;

@SpringBootApplication
public class Day26Application implements CommandLineRunner{

	public static void main(String[] args) {
		SpringApplication.run(Day26Application.class, args);
	}

	@Autowired
	private TVShowRepo repo;

	@Override
	public void run(String... args) throws Exception {
		for (Document doc : repo.findShowsByName("Love")) {
			String name = doc.getString("name");
			List<String> genres = doc.getList("genres", String.class);
			System.out.printf("name: %s, genres: %s\n",name, genres );
			System.out.printf("doc to json:: ", doc.toJson());

			// System.out.printf("show by lang: %d\n", TVShowRepo.countShowsByLanguage("english"));
			// System.out.printf("show by type: %s", TVShowRepo.getTypesByRating(7));
		}
		System.exit(0);
		
	}

}
