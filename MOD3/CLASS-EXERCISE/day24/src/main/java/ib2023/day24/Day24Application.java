package ib2023.day24;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import ib2023.day24.service.AccountServices;
import ib2023.day24.service.AccountsException;

@SpringBootApplication
public class Day24Application implements CommandLineRunner{

	public static void main(String[] args) {
		SpringApplication.run(Day24Application.class, args);
	}

	@Autowired
	AccountServices services;


	@Override
	public void run(String... args) throws Exception {
		try {
			services.fundTransfer("1234","abcd", 100);
		} catch (AccountsException e) {
			System.out.printf(">>>> error: %s\n".formatted(e.getMessage()));
		}
	}

}
