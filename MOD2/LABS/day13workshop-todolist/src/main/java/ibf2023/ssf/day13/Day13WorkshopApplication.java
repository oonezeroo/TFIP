package ibf2023.ssf.day13;

import org.apache.catalina.core.ApplicationContext;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.filter.CommonsRequestLoggingFilter;

@SpringBootApplication
public class Day13WorkshopApplication {

	public static void main(String[] args) {
		SpringApplication.run(Day13WorkshopApplication.class, args);
	}

	@Bean
    public CommonsRequestLoggingFilter log() {
        CommonsRequestLoggingFilter logger = new CommonsRequestLoggingFilter();
        logger.setIncludeClientInfo(true);
        logger.setIncludeQueryString(true);
        return logger;
    }

	@Bean
    public CommandLineRunner commandLineRunner(ApplicationArguments cliArgs) {
        return args -> {
            // Access command-line arguments

            // Check if an option is set
            if (cliArgs.containsOption("port")) {
                System.out.println("Port is set: " + cliArgs.getOptionValues("port"));
            }

            // Example of processing other options
            if (cliArgs.containsOption("logLevel")) {
                System.out.println("Log level is set: " + cliArgs.getOptionValues("logLevel"));
            }
        };
    }

	// run         mvn spring-boot:run -Dspring-boot.run.arguments="--port=3000 --logLevel=TRACE"


}
