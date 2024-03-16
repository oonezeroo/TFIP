package fc;

import java.net.Socket;

public class CookieClientHandler implements Runnable {
    Socket socket;
    String cookieFile;

    public CookieClientHandler(Socket socket, String cookieFile) {

        this.socket = socket;
        this.cookieFile = cookieFile;
    }

    @Override
    public void run() {
        System.out.println("Starting a client thread");
        System.out.println("thread: " + Thread.currentThread().getName());
        System.out.println("thread: " + Thread.currentThread().threadId());
        NetworkIO netIO = null;
        String clientRequest = "";
        String sendCookie = "";
        try {            
            netIO = new NetworkIO(socket);
            while (true) {
                clientRequest = netIO.read();
                if (clientRequest.trim().equals("get-cookie")) {
                    Cookie cookie = new Cookie();
                    sendCookie = cookie.getRandomCookie(this.cookieFile);
                    netIO.write(sendCookie);
                    break;
                }
                if (clientRequest.trim().toLowerCase().equals("quit")) {
                    System.out.println("client wants to quit");
                    netIO.write("bye");
                    netIO.close();
                    break;
                } else {
                    System.out.println("invalid input");
                    netIO.write("invalid input");
                    break;
                }

            }
            netIO.close();
            socket.close();
            System.out.println("exit thread");
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
