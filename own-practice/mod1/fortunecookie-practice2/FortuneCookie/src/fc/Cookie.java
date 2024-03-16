package fc;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Cookie {
    private List<String> cookies = new ArrayList<>();

    public String getRandomCookie(String cookieFile)throws IOException{
        BufferedReader br = new BufferedReader(new FileReader(cookieFile));
        String lines = "";
        while ((lines = br.readLine()) != null){
            cookies.add(lines);
        }
        br.close();

        Random rand = new Random();
        int index = rand.nextInt(cookies.size());
        return cookies.get(index);
    }

}
