import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class closeSocketin15 {
    private static final String SERVER_ADDRESS = "example.com";
    private static final int SERVER_PORT = 8080;
    private static final int TIMEOUT_SECONDS = 15;

    public static void main(String[] args) {
        ExecutorService executor = Executors.newSingleThreadExecutor();
        try (Socket socket = new Socket()) {
            // Connect to the server with a timeout
            socket.connect(new InetSocketAddress(SERVER_ADDRESS, SERVER_PORT), TIMEOUT_SECONDS * 1000);

            // Get OutputStream and InputStream from the socket
            OutputStream outputStream = socket.getOutputStream();
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(outputStream);
            InputStream inputStream = socket.getInputStream();
            ObjectInputStream objectInputStream = new ObjectInputStream(inputStream);

            // Perform message exchange within the time limit
            Future<Void> future = executor.submit(() -> {
                // Implement the message exchange logic here
                return null;
            });

            future.get(TIMEOUT_SECONDS, TimeUnit.SECONDS); // Wait for completion or timeout

        } catch (IOException | TimeoutException e) {
            System.err.println("Connection timed out or encountered an IO error: " + e.getMessage());
        } catch (InterruptedException | ExecutionException e) {
            System.err.println("Execution interrupted or encountered an error: " + e.getMessage());
        } finally {
            executor.shutdownNow(); // Shutdown the executor
        }
    }
}
