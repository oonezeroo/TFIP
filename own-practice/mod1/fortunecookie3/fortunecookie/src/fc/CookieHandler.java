package fc;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;

public class CookieHandler {
    private List<String> cookies = new LinkedList<>();

    

    public CookieHandler() {
       
    }

    public String getRandomCookie(String cookieFile) throws IOException{
        String randomCookie = "No cookies for you";
        Random rand = new Random();
        cookies = getCookieFromfile(cookieFile);
        int i = rand.nextInt(cookies.size());
        randomCookie = cookies.get(i);
        return randomCookie;
    }

    public List<String> getCookieFromfile(String cookieFile)throws IOException{
        BufferedReader br = new BufferedReader(new FileReader(cookieFile));
        
        String lines;
        while((lines = br.readLine()) != null){
            cookies.add(lines);
        }
        return cookies;
    }


 
}
