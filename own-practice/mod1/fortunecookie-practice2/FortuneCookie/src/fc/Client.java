package fc;

import java.io.Console;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;

public class Client {
    public static void main(String[] args) throws Exception {
        int port = 3000;
        String host = "";
        if (args.length > 0) {
            String[] arguments = args[0].split(":");
            host = arguments[0];
            port = Integer.parseInt(arguments[1]);
            System.out.printf("Client on %d, host %s\n", port, host);
        } else
            System.out.println("Invalid args");

        boolean disconnected = false;
        while (!disconnected) {

            try (Socket socket = new Socket(host, port);
                    InputStream is = socket.getInputStream();
                    DataInputStream dis = new DataInputStream(is);
                    OutputStream os = socket.getOutputStream();
                    DataOutputStream dos = new DataOutputStream(os);) {

                String input = "";
                Console cons = System.console();
                input = cons.readLine("Type \'get-cookie\'\n> ");
                dos.writeUTF(input);
                dos.flush();

                String read = dis.readUTF();
                if (read.contains("for you")) {
                    System.out.printf(read);
                } if (read.contains("bye")) {
                    System.out.println();
                    socket.close();
                    disconnected = true;
                }
                
                else {
                    System.out.println(read);

                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
