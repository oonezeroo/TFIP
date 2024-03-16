package fc;

import java.io.Console;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;

public class Client {
    public static void main(String[] args) throws Exception {
        System.out.println("Client side...");
        int port = 3000;
        String host = "";

        String[] argument = args[0].split(":");
        host = argument[0];
        port = Integer.parseInt(argument[1]);
        System.out.printf("Client %s running on port %d\n", host, port);

        Socket socket = null;
        try {
            

            boolean clientDisconnected = false;
   
            InputStream is = null;
            OutputStream os = null;

            while (!clientDisconnected) {
                socket = new Socket(host, port);
               
                is = socket.getInputStream();
                DataInputStream dis = new DataInputStream(is);
                os = socket.getOutputStream();
                DataOutputStream dos = new DataOutputStream(os);
                Console console = System.console();
                String input = console.readLine("Type \'get-cookie\' to request one\n > ");
                dos.writeUTF(input);
                dos.flush();

                String serverResponse = dis.readUTF();
                if (serverResponse.contains("here's the cookie")) {
                    System.out.printf("%s \n\n", serverResponse);

                } else System.err.println(serverResponse);

         
            }

        } catch (IOException e) {
            e.printStackTrace();
            socket.close();

        }

    }
}
