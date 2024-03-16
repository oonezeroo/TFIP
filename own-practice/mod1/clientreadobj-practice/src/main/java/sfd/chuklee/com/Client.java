package sfd.chuklee.com;

import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.Arrays;

public class Client {
    public static void main(String[] args) {
        System.out.println("CLIENT SIDE...");

        int port = 80;
        String host = "localhost";
        Socket socket = null;
        OutputStream os = null;
        InputStream is = null;
        try {

           
                socket = new Socket(host, port);
                os = socket.getOutputStream();
                ObjectOutputStream oos = new ObjectOutputStream(os);
                is = socket.getInputStream();
                ObjectInputStream ois = new ObjectInputStream(is);
            
                String serverReuqest = (String) ois.readObject();
                // String serverReuqest = "1234abcd 97,35,82,2,45";
                String[] hexInt = serverReuqest.split(" ");
                String requestID = hexInt[0];
                
                int [] allinterger = Arrays.stream(hexInt[1].split(","))
                                        //.mapToInt(Integer::parseInt)
                                          .mapToInt(i -> Integer.parseInt(i))
                                          .toArray();
                // System.out.println(Arrays.toString(allinterger));
                int total = 0;
                
                for (int j = 0; j < allinterger.length; j++) {
                    total += allinterger[j];
                }
                float average = (float) total / allinterger.length;
                System.out.println(average);

                String name = "John";
                String email ="john@gmail.com";

                oos.writeObject(requestID);
                oos.writeObject(name);
                oos.writeObject(email);
                oos.writeObject(average);

                if (ois.readBoolean() == true) {
                    System.out.println("success");
                } else {
                    String fail = (String)ois.readObject();
                    System.out.printf("Failed \n", fail);
                }


        } catch (Exception e) {
            e.printStackTrace();
            } finally {
            try {
            socket.close();
            } catch (IOException e) {
            e.printStackTrace();
            }
        }
    }
}
