package sg.edu.nus.iss.baccarat.client;

import java.io.Console;
import java.io.EOFException;
import java.io.IOException;
import java.net.Socket;

import sg.edu.nus.iss.baccarat.NetworkIO;

public class ClientApp {

    public static void main(String[] args) throws IOException {
        System.out.println("Client side...");
        String[] connectionArgs = args[0].split(":");
        System.out.println("ARG1 " + connectionArgs[0]);
        System.out.println("ARG2 " + connectionArgs[1] + "\n");

        // connection handling
        Socket socket = new Socket(connectionArgs[0], Integer.parseInt(connectionArgs[1]));
        NetworkIO clientNetIO = new NetworkIO(socket);
        System.out.println(
                "Welcome!\nType \'Login yourname 100\' to get started.");
        // use console
        Console console = System.console();
        // pause game boolean
        boolean pausegame = false;

        // Start client interaction
        try {

            while (!pausegame) {
                String userInput = console.readLine(">>> ").toLowerCase();
                clientNetIO.dosWrite(userInput);

                String serverResponse = clientNetIO.disRead(String.class);

                if (serverResponse.contains("No account found")) {
                    System.out.println(serverResponse);
                } else if (serverResponse.contains("Logined")) {
                    System.out.printf(serverResponse);
                } else if (serverResponse.contains("insufficient")) {
                    System.out.println("Insufficient account balance.\nBet smaller or stop playing if you left 0 in your account.\nYou can type \'Exit\' to end the session.");
                } else if (serverResponse.contains("Deal")) {
                    System.out.println("Type \'Deal player OR banker\' to choose");
                } else if (serverResponse.contains("Start")) {
                    System.out.println("Tye \'Start\' to start game");
                } else if (serverResponse.contains("Invalid")) {
                    System.out.println("Invalid input! Please try again");
                } else if (serverResponse.contains("Bet result")) {
                    System.out.println(serverResponse);
                    System.out.println("\nType \'Bet 20 or any amount\' to start next round or \'Exit\'");
                } else {
                    System.out.println("Invalid input");
                }

                if (userInput.equalsIgnoreCase("Exit")) {
                    pausegame = true;
                    System.out.println("Bye!");
                }

            }
        } catch (EOFException eof) {
            // handle server close quietly
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            socket.close();
            clientNetIO.close();
        }
    }
}
