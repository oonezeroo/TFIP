package sfd.chuklee.com;

import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Server 
{
    public static void main( String[] args ) throws IOException
    {
        System.out.println( "SERVER SIDE...\n\n");

        int port = 80;
        ServerSocket serverSocket = null;
        Socket clientSocket = null;
        OutputStream os = null;
        InputStream is = null;
        ExecutorService executor = null;
        try {
            serverSocket = new ServerSocket(port);
            System.out.printf("Server on port %d", port);

            final ServerSocket finalServerSocket = serverSocket; 
            long startTime = System.currentTimeMillis(); // Record the start time
            executor = Executors.newSingleThreadExecutor();

            executor.submit(() -> {
                while (true) {
                    long elapsedTime = System.currentTimeMillis() - startTime;
                    if (elapsedTime >= 15 * 1000) {
                        
                            try {
                                finalServerSocket.close();
                                System.out.println("ServerSocket has closed after " + 15 + " seconds");
                            System.out.flush();
                            break;
                            } catch (IOException e) {
                                e.printStackTrace();
                            } // Close the ServerSocket after timeout
                           
                       
                    }
                }
            });
            

            clientSocket = serverSocket.accept();
                System.out.println("waiting for client...\n");

            os = clientSocket.getOutputStream();
            ObjectOutputStream oos = new ObjectOutputStream(os);
            is = clientSocket.getInputStream();
            ObjectInputStream ois = new ObjectInputStream(is);
            

            // write to client

            oos.writeObject("1234abcd 97,35,82,2,45");

            while (true) {
                try {
                    String requestId = (String) ois.readObject();
                    String name = (String) ois.readObject();
                    String email = (String) ois.readObject();
                    Float average = (Float) ois.readObject();
                    System.out.println("Request Id: " + requestId);
                    System.out.println("Name: " + name);
                    System.out.println("Email: " + email);
                    System.out.println("Average: " + average);

                    if (email.contains("@")) {
                        oos.writeBoolean(true);
                    } else {
                        oos.writeObject("wrong email");
                    }
                    oos.flush();
                    break;
                } catch (Exception e) {
                    e.printStackTrace();
                }
               
                
            }
        } catch (Exception e) {
            e.printStackTrace();
        }finally {
            try {
                clientSocket.close();
                serverSocket.close();
                executor.shutdown(); 
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        
    }
}
