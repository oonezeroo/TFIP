package route.self_practice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import route.self_practice.repo.MovieRepo;

@SpringBootApplication
public class SelfPracticeApplication implements CommandLineRunner{

	public static void main(String[] args) {
		SpringApplication.run(SelfPracticeApplication.class, args);
	}


	@Autowired
	private MovieRepo repo;

	@Override
	public void run(String... args) throws Exception {
		System.out.println("yesy");
		System.out.println(repo.getMovieByTitle("en"));
	}

}
