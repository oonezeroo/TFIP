package sdf.chuklee.com.client;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.Arrays;

public class ClientApp {
    public static void main(String[] args) {
        System.out.println("ClientApp.main()");
        // connection
        String[] connInfo = args[0].split(":");
        System.out.println(connInfo[0] + " " + connInfo[1]);

        try {
            
                Socket sock = new Socket(connInfo[0], Integer.parseInt(connInfo[1]));

                // get outputstream first with new obj
                OutputStream os = sock.getOutputStream();
                DataOutputStream dos = new DataOutputStream(os);

                // get inputstream with new obj
                InputStream is = sock.getInputStream();
                DataInputStream dis = new DataInputStream(is);
                

                    // get data from server
                    String dataFromServer = dis.readUTF();
                    System.out.println(dataFromServer);

                    // handle the data: get request ID & calculate avg of ints
                    String[] idAndInt = dataFromServer.split(" ");
                    String requestId = idAndInt[0];
                    System.out.println(requestId);
                    String[] stringIntegers = idAndInt[1].split(",");
                    int[] numbersArray = new int[stringIntegers.length];
                    for (int i = 0; i < stringIntegers.length; i++) {
                        numbersArray[i] = Integer.parseInt(stringIntegers[i]);
                    }

                    System.out.println(Arrays.toString(numbersArray));
                    
                    int sum = 0;
                    for (int i = 0; i < numbersArray.length; i++) {
                        sum += numbersArray[i];
                    }
                    System.out.println("Sum: " + sum);

                    float floatAverage = (float)sum / numbersArray.length;
                    System.out.println("Avg: " + floatAverage);

                    // hard code name, email
                    String name = "Dodojojo";
                    String email = "dojo@gmail.com";

                    // write back to server
                    dos.writeUTF(requestId);
                    dos.writeUTF(name);
                    dos.writeUTF(email);
                    dos.writeFloat(floatAverage);
                    dos.flush();

                    try{
                    boolean resFromServer = dis.readBoolean();
                    System.out.println(resFromServer);
                    if (resFromServer == true) {
                        System.out.println("SUCCESS");
                    }
                    sock.close();
                }catch (IOException e) {
                    sock.close();
                    e.printStackTrace();
                }
           

        }

        catch (Exception e) {
            e.printStackTrace();
        }

    }
}