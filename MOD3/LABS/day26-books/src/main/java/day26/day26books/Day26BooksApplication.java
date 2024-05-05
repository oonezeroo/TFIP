package day26.day26books;

import org.bson.Document;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import day26.day26books.repo.LibraryRepo;

@SpringBootApplication
public class Day26BooksApplication implements CommandLineRunner{

	public static void main(String[] args) {
		SpringApplication.run(Day26BooksApplication.class, args);
	}

	@Autowired
	private LibraryRepo repo;

	@Override
	public void run(String... args) throws Exception {
		for (Document doc : repo.getBooksByTitle("Harry")) {
			String book = doc.getString("title");
			System.out.println("title: " + book);
			System.out.println(doc.toJson());
		}


		// for (Document string : repo.showBookByTitle("10")) {
		// 	System.out.println(string + "here is itsss");
		// }
	}

}
