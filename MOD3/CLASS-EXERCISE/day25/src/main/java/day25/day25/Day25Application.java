package day25.day25;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

import day25.day25.service.MessageServiceProcessor;

@SpringBootApplication
@EnableAsync // enable async/threading for the application!!!!
public class Day25Application implements CommandLineRunner{

	@Autowired
	private MessageServiceProcessor processor;

	public static void main(String[] args) {
		SpringApplication.run(Day25Application.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		processor.start();
	}

}
