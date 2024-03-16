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

        int port = 3000;
        String cookieFileName = "";
        if (args.length > 0) {
            port = Integer.parseInt(args[0]);
            cookieFileName = args[1];
        }

        boolean serverDisconnected = false;
        boolean stopReadWrite = false;
        OutputStream os = null;
        InputStream is = null;
        CookieHandler cookieHandler = new CookieHandler();

        try (ServerSocket serverSocket = new ServerSocket(port);) {

            System.out.printf("Server running on port ", port);
            while (!serverDisconnected) {
                System.out.println("waiting for client to req...");
                Socket clientSocket = serverSocket.accept();

                is = clientSocket.getInputStream();
                DataInputStream dis = new DataInputStream(is);
                os = clientSocket.getOutputStream();
                DataOutputStream dos = new DataOutputStream(os);

                while (!stopReadWrite) {
                    try {

                        String clientRequest = dis.readUTF();
                        System.out.println("receive request from client...");
                        if (clientRequest.equals("get-cookie")) {
                            // get random cookie from cookie file txt
                            String randomCookie = cookieHandler.getRandomCookie(cookieFileName);
                            System.out.println(randomCookie);
                            dos.writeUTF(("here's the cookie! ").concat(randomCookie));
                            dos.flush();
                            break;
                        }
                        if (clientRequest.equals("close")) {
                            dos.writeUTF("bye");
                            dos.flush();
                            clientSocket.close();
                            break;
                        } else {
                            dos.writeUTF("invalid input");
                            dos.flush();
                        }
                    } catch (EOFException e) {
                        e.printStackTrace();
                        clientSocket.close();
                        break;
                    }
                }

            }

        } catch (IOException e) {
            e.printStackTrace();

        }
    }
}
