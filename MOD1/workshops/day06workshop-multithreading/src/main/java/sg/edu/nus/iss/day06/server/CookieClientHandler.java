package sg.edu.nus.iss.day06.server;

import java.io.IOException;
import java.net.Socket;


// a sub process
// a connection must come in from client side to connect to server that instantial a socket
// this is runnable
// exceptions handle within inside
// uses network IO to read and write
public class CookieClientHandler implements Runnable{

    private Socket sock;
    private String cookieFile;

    public CookieClientHandler(Socket s, String cookieFile){
        this.sock = s;
        this.cookieFile = cookieFile;
    }
    @Override
    public void run() {
        // TODO Auto-generated method stub
        System.out.println("CookieHandler: run");
        System.out.println("thread: " + Thread.currentThread().getName());
        System.out.println("thread: " + Thread.currentThread().threadId());
        NetworkIO nio = null;
        String req = "";

        try {
            nio = new NetworkIO(sock);
            while (true) {
                nio.read();
                if (req.equals("exit"))
                    break;
                if (req.trim().equals("get-cookie")){
                    String cookie = Cookie.getRandomCookie(cookieFile);
                    nio.write("cookie-text," + cookie);
                    break;
                }else {
                    nio.write("invalid request");
                }

            }
            
        } catch (Exception e) {
           e.printStackTrace();
        }finally{
            try {
                nio.close();
                sock.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
    
}
