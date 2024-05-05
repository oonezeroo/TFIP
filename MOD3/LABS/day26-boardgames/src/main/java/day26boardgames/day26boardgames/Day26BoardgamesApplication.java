package day26boardgames.day26boardgames;



import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import day26boardgames.day26boardgames.model.Comments;
import day26boardgames.day26boardgames.repo.CommentRepo;
import day26boardgames.day26boardgames.repo.GameRepo;
import day26boardgames.day26boardgames.service.CommentService;
import day26boardgames.day26boardgames.service.GameService;

@SpringBootApplication
public class Day26BoardgamesApplication implements CommandLineRunner{

	public static void main(String[] args) {
		SpringApplication.run(Day26BoardgamesApplication.class, args);
	}

	@Autowired
	private GameService service;

	@Autowired
	private GameRepo repo;

	@Autowired
	private CommentRepo crepo;

	@Autowired
	private CommentService cService;

	@Override
	public void run(String... args) throws Exception {
		System.out.println("\nFindGameByName:::: " + service.findGameByName("acquire", 25, 0));
		System.out.println("\nFindGameByRanking:::: " + service.findGameByRanking(864, 25, 0));
		System.out.println("\nFindGameById:::: " + service.findGameById(34277));
		Comments c = new Comments("Coco", 7, "can play awhile without getting bored", 9, new Date());
		System.out.println("\n created review count:::: " +crepo.createReview(c));
		System.out.println("\nfind latest review:::: " + cService.getLatestReview("662dcc8e89ee0950ffdf19bc"));
		System.out.println("\nGet review with history:::: " + cService.getReviewWithHistory("662dcc7989ee0950ffdf19b9"));
		System.out.println("\n get highest rated game::: " + crepo.getHighestRatedGame());
	}

}
