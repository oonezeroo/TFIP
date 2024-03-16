import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class App {
    public static void main(String[] args) throws Exception {
        
        ////////////////////////////// Read files /////////////////////////////
        // take arg[0] as dir name
        String directoryName = args[0];
        // System.out.println(directoryName);

        // get path of dir
        File directory = new File(directoryName);

        // listfiles
        File[] listOfFiles = directory.listFiles();
        // System.out.println(listOfFiles);

        // loop thru to get name of each file
        StringBuilder filesnames = new StringBuilder();
        for (File file : listOfFiles) {
            if (file.isFile()) {
                filesnames.append(file.getAbsolutePath() + " ");
                // System.out.println("stringbuilder " + filesnames);
            }
        }
        String stringbuilderToString = filesnames.toString();
        String[] arr = stringbuilderToString.split(" ");
        // System.out.println(Arrays.toString(arr));

        StringBuilder allContent = new StringBuilder();

        // get path of each file and readlines
        for (String eachFile : arr) {
            try (BufferedReader br = new BufferedReader(new FileReader(eachFile))) {
                String line = br.readLine();
                allContent.append(line).append(" ");
            } catch (Exception e) {
                e.printStackTrace();
            }

        }
        // System.out.println(allContent + "\n");





        /////////////////// Clean Data /////////////////////////

        // store lines in an string, tolowercase
        String content = allContent.toString().toLowerCase();

        // remove punctuations and special char from array,
        String cleanContent = content.replaceAll("[^a-zA-Z\s]", "");
        // System.out.println("CLEANNNED DATAAAAAAAAAAAAA: " + cleanContent);

        // store cleanContent in Arraylist
        String[] contentarray = cleanContent.split(" ");




        /////////////////////// create wordMap, Sting as current word, List of String /////////////////////////
        Map<String, List<String>> wordMap = new HashMap<>();

        // loop thru data to get current and next word
        for (int i = 0; i < contentarray.length - 1; i++) {
            String currentWord = contentarray[i];
            String nextWord = contentarray[i + 1];

            // if current is not in the wordMap's key, add current word + init a Arraylist
            if (!wordMap.containsKey(currentWord)) {
                wordMap.put(currentWord, new ArrayList<>());
                // System.out.println("wordmap:" + wordMap);
            }

            // Create a List type for wordMapget(key) which is the Arraylist, FINALLY DECLARING the new Arraylist
            List<String> nextWords = wordMap.get(currentWord);
            // add nextWords into the Arraylist
            nextWords.add(nextWord);
            // System.out.println(wordMap);

 
        }




        ////////////////////////////// calculate probability hashmap //////////////////////////
        // create hashmap for probability
        Map<String, Map<String, Double>> probabilityMap = new HashMap<>();

        // loop thru the word map to get Currentword and the list of nextword
        for (Map.Entry<String, List<String>> entry : wordMap.entrySet()) {
            String currentWord = entry.getKey();

            List<String> nextWords = entry.getValue();

            // Create a hashmap to store next word and probability in that set in list
            Map<String, Double> nextWordProb = new HashMap<>();
            int totalOccurence = nextWords.size();

            // Calculate frequency of next word in NextWords
            for (String nextWord : nextWords) {
                int frequency = Collections.frequency(nextWords, nextWord);
                // calculate probability of each set of next words
                Double probability = (double) frequency / totalOccurence;
                // put the key(nextword) and probability inside
                nextWordProb.put(nextWord, probability);
            }
            // put currentword(key), nexWordProb(value) into the probabilitymap
            probabilityMap.put(currentWord, nextWordProb);
        }


        ////////////////////////////// Print the probability ////////////////////////////

        // loop thru probability hashmap
        for ( Map.Entry<String, Map<String, Double>> entry : probabilityMap.entrySet()) {
            String printCurrentWord = entry.getKey();
            Map<String, Double> printNextWordProb = entry.getValue();
            String printNextWordProbString = printNextWordProb.toString();
            String printNextWordProbFinal = printNextWordProbString.replaceAll("[^a-zA-Z0-9.\\s]", " ");
            System.out.printf("%s \n", printCurrentWord);
            System.out.printf("\t %s\n", printNextWordProbFinal);
        }
        

    }

}
