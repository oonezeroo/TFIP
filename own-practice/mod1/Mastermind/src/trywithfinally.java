import java.io.FileInputStream;
import java.io.IOException;

public class trywithfinally {
    FileInputStream fis = null;

    public void io() {
        try {
            try (FileInputStream innerFis = new FileInputStream("example.txt")) {
                fis = innerFis;
                // Use innerFis to read from the file
            }
        } catch (IOException e) {
            // Handle exceptions
        } finally {
            if (fis != null) {
                try {
                    fis.close();
                } catch (IOException e) {
                    // Handle close() exceptions if necessary
                }
            }
        }
    }

}
