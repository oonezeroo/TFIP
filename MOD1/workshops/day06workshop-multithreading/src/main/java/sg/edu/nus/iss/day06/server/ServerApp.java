package sg.edu.nus.iss.day06.server;


import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.stream.Collectors;
import java.util.stream.Stream;

// main class main thread declare sockets

public class ServerApp {
    public static void main(String[] args) {
        int portNumber = 3000;
        if(args.length > 0)
            portNumber = Integer.parseInt(args[0]);

        String cookieFile = args[1];
        
        ExecutorService tp = Executors.newFixedThreadPool(2);
        try (ServerSocket server = new ServerSocket(portNumber)){
            System.out.println("Server running on listening port");
            while(true){
                Socket socket = server.accept();
                CookieClientHandler cch = new CookieClientHandler(socket, cookieFile);
            tp.submit(cch);
            }

        }
            
         catch (Exception e) {
            // TODO: handle exception
            e.printStackTrace();
        }
        
    }

}
