package ibf2023.day13addressbook;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Day13addressbookApplication {

	private static String path;

	public static void main(String[] args) {
		SpringApplication.run(Day13addressbookApplication.class, args);

		if (!args[0].equals("--dataDir")) {
			System.err.println("Error: Please specify the --dataDir option.");
			System.exit(1);
		}

		path = args[1];
		// "src/main/resources/opt/tmp/data";
		if (path != null) {
			Path dataDir = Paths.get(path);
			if (!Files.exists(dataDir)) {
				try {
					Files.createDirectories(dataDir);
					System.out.println(("Directory created: ").concat(path));
	
				} catch (IOException e) {
					e.printStackTrace();
					System.exit(1);
				}
			}
		}
		
	
	}

	public static String getDataDirPath(){
		return path;
	}



}
