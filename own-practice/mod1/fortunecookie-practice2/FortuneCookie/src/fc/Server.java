package fc;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;


public class Server {
    public static void main(String[] args) throws Exception {
        System.out.println("this is server side...");

        // port listen 1234, cookiefile
        int port = 3000;
        String cookieFile = "";
        if (args.length > 0) {
            port = Integer.parseInt(args[0]);
            cookieFile = args[1];
            
        } else
            System.out.println("Invalid args");

        boolean disconnected = false;
        boolean notReadWriting = false;

       
        try (ServerSocket serverSocket = new ServerSocket(port);) {
            System.out.printf("Server on %d\n", port);
            while (!disconnected) {
                try (Socket clientSocket = serverSocket.accept();
                        InputStream is = clientSocket.getInputStream();
                        DataInputStream dis = new DataInputStream(is);
                        OutputStream os = clientSocket.getOutputStream();
                        DataOutputStream dos = new DataOutputStream(os);) {

                    while (!notReadWriting)  {
                        String readClient= dis.readUTF();
                        if (readClient.contains("get-cookie")) {
                            System.out.println("client asking for cookie\n");
                            // cookie obj, get random cookie
                            Cookie cookie = new Cookie();
                            String randomCookie = "No cookie found";
                            randomCookie = cookie.getRandomCookie(cookieFile);
                            System.out.println(randomCookie);
                            dos.writeUTF(randomCookie.concat(" for you\n"));
                            dos.flush();
                            break;
                        }
                        if (readClient.toLowerCase().contains("quit")) {
                            System.out.println("client says bye");
                            dos.writeUTF("bye");
                            dos.flush();
                            clientSocket.close();
                            
                            break;
                        } else {
                            System.out.println("client said something else");
                            dos.writeUTF("invalid");
                            dos.flush();
                            break;
                        }
                          
                    } 
                } catch (EOFException e) {
                   e.printStackTrace();
                   serverSocket.close();
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        } 
        

    }
}
