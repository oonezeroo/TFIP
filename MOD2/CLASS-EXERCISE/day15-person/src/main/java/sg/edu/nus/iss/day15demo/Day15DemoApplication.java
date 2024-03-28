package sg.edu.nus.iss.day15demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import sg.edu.nus.iss.day15demo.model.Person;
import sg.edu.nus.iss.day15demo.repo.TestRepo;
import sg.edu.nus.iss.day15demo.service.PersonService;
import sg.edu.nus.iss.day15demo.utils.Util;

@SpringBootApplication
public class Day15DemoApplication implements CommandLineRunner{


	@Autowired
	TestRepo testRepo;


	@Autowired
	PersonService personService;


	public static void main(String[] args) {
		SpringApplication.run(Day15DemoApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		// testRepo.storeValueData("count", String.valueOf(1000));
		// String countValue = testRepo.retrieveValueData("count");
		// System.out.println("count from redis: " + countValue);

		// testRepo.storeValueData("email", "jupi@email.com");
		// String email = testRepo.retrieveValueData("email");
		// System.out.println("Email from redis: " + email);

		// testRepo.addToList("cart", "apple");
		// testRepo.addToList("cart", "pear");
		// testRepo.addToList("cart", "orange");
		// List<String> fruits = testRepo.getList("cart");
		// for (String fruit : fruits) {
		// 	System.out.println(fruit);
		// }

		// fruits.forEach(System.out::println);

		Person p = new Person(1, "Darryl", 20000);
		personService.addPerson(Util.KEY_PERSON, p);
		p = new Person(2, "Farm", 25000);
		personService.addPerson(Util.KEY_PERSON, p);
		p = new Person(3, "Felicia", 30000);
		personService.addPerson(Util.KEY_PERSON, p);

		List<Person> persons = personService.getPersonList(Util.KEY_PERSON);

		for(Person per: persons) {
			System.out.println("Record :" + per.toString());
		}
	}



}
