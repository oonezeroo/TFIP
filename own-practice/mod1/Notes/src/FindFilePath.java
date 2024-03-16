import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class FindFilePath {
    public static void main(String[] args) {
        // Specify the folder name in the root folder
        String folderName = "yourFolder"; // Update this with the actual folder name

        // Specify the filename
        String filename = "example.txt"; // Update this with the actual filename

        // Construct the full path to the file
        File folder = new File(folderName);
        String filePath = folder.getPath() + File.separator + filename;

        // Create a File object with the full path
        File file = new File(filePath);

        try {
            // Create a Scanner to read the file
            Scanner scanner = new Scanner(file);

            // Read and process the file content
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                System.out.println(line);
            }

            // Close the scanner
            scanner.close();
        } catch (FileNotFoundException e) {
            // Handle file not found exception
            System.err.println("File not found: " + filePath);
            e.printStackTrace();
        }
    }
}
