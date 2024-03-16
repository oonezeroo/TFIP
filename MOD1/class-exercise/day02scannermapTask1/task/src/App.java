import java.util.Map;
import java.io.Console;
import java.util.HashMap;
import java.util.Scanner;


public class App {
    public static void main(String[] args) throws Exception {
        // create empty string for input later
        String input = "";
        // define console
        Console cons = System.console();   
        // read from console and put into string     
        input =cons.readLine("insert words: ");
        input = input.toLowerCase(); // change to lowercase
        
        // create a map to store key and value(quantity)
        Map<String, Integer> wordMap = new HashMap<>();   
        // scanner
        Scanner scan = new Scanner(input);
        String word = "";
        while(scan.hasNext()){
            word = scan.next();

            if (wordMap.get(word) == null) {
                wordMap.put(word, 1);
            
            } else {
                wordMap.put(word, (wordMap.get(word)) + 1);
            } 

        }

        // print out the map entryset
        for(Map.Entry<String, Integer> entry: wordMap.entrySet()) {
            System.out.println(entry.getKey() + "---> Count: " + entry.getValue());
        }



    }
}



