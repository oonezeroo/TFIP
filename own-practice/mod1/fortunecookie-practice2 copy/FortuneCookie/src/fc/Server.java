package fc;


import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Server {
    public static void main(String[] args) throws Exception {
        System.out.println("SERVER SIDE...");

        // port listen 1234, cookiefile
        int port = 3000;
        String cookieFile = "";
        if (args.length > 0) {
            port = Integer.parseInt(args[0]);
            cookieFile = args[1];

        } else
            System.out.println("Invalid args");

        
        ExecutorService threadPool = Executors.newFixedThreadPool(2);
        ServerSocket serverSocket = new ServerSocket(port);
        System.out.printf("Server on ... %d\n", port);


            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("client connected");
                CookieClientHandler cookieClientHandler = new CookieClientHandler(clientSocket, cookieFile);
                threadPool.submit(cookieClientHandler);
                System.out.println("Submitted to threadpool");
                
            }
           
        }
    }

