package revision.task1;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


import revision.task1.model.Products;

import revision.task1.service.DataService;

@SpringBootApplication
public class Task1Application implements CommandLineRunner{

	@Autowired
	DataService dataService;

	

	public static void main(String[] args) {
		SpringApplication.run(Task1Application.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		List<Products> jsonData = dataService.readJson();
		for (Products product : jsonData) {
			String id = String.valueOf(product.getId());
			String productJsonstring = product.toString();
			dataService.saveProducts(id, productJsonstring);
		}
	}

}
