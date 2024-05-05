package ibf2023.paf.day25;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

import ibf2023.paf.day25.services.MessageProcessor;
import ibf2023.paf.day25.services.QueueMessage;

@SpringBootApplication
@EnableAsync // Enable async/threading for the application
public class Day25Application implements CommandLineRunner {

	@Autowired
	private MessageProcessor processor;

	@Autowired
	private QueueMessage messager;

	public static void main(String[] args) {
		SpringApplication.run(Day25Application.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		processor.start();


		String jsonMessage = "{\"id\":\"xyp\",\"message\":\"ermmmm...\"}";
        messager.pushToJsonQueue("myqueue", jsonMessage);
	}

}
