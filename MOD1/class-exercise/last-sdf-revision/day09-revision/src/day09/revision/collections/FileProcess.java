package day09.revision.collections;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.Optional;



public class FileProcess {
    public static void main(String[] args) throws Exception {
        // imperative(args[0]);
            functional(args[0]);
    }



    public static void functional(String fn){
        try (FileReader fr = new FileReader(fn)) {
            BufferedReader br = new BufferedReader(fr);
            Optional<Integer> opt = br.lines()
                .map(line -> line.replaceAll("\\p{Punct}", ""))
                .map(line -> line.split(" "))
                .filter(words -> words.length >= 7)
                // .count()
                .map(words -> words.length)
                .reduce((accumulator, count) -> accumulator + count)
                ; 
                System.out.printf("total num of words: %d ", opt.get());


            
        } catch (Exception e) {
            // TODO: handle exception
        }
    }

        public static void imperative(String fn) throws Exception{

            try (FileReader reader = new FileReader(fn)) {
                BufferedReader br = new BufferedReader(reader);
                String line;
                int total = 0;
                while (null != (line = br.readLine())) {
                    System.out.printf(">>> ling %s\n", line);


                    // map string to string
                    line = line.replaceAll("\\p{Punct}", "");
    
                    // convert string to string array
                    String[] words = line.split("\\s+");
    
                    // filter
                    if (words.length < 7) { // takes a boolean function, known as predicate
                       continue;
                    }
                    System.out.printf("Number of words: %s , %d", line, line.length());
    
                    // reduce it back to 1 value
                    total++;
                }
                System.out.printf("total: %d", total);
            }
        
 
    }
}
