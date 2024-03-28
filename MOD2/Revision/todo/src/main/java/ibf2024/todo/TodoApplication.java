package ibf2024.todo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import ibf2024.todo.model.Todo;
import ibf2024.todo.service.DataService;

@SpringBootApplication
public class TodoApplication implements CommandLineRunner{

	public static void main(String[] args) {
		SpringApplication.run(TodoApplication.class, args);
	}

	@Autowired
	DataService dataService;

	@Override
	public void run(String... args) throws Exception {
		List<Todo> listOfTodo = dataService.readDataFromFile();
		for (Todo todo : listOfTodo) {
			dataService.createTodo(todo);
		}

}
}