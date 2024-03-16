package sg.edu.nus.iss;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class App {
    public static void main(String[] args) {

        // find path of dir
        String dirName = args[0];
        File directory = new File(dirName);

        // System.out.println(dirName);
        // listfile, get name
        File[] listOfFiles = directory.listFiles();
        // System.out.println(Arrays.toString(listOfFiles));

        // read file
        StringBuilder sb = new StringBuilder();
        String line;
        try {
            for (File file : listOfFiles) {
                BufferedReader br = new BufferedReader(new FileReader(file));
                while ((line = br.readLine()) != null) {
                    sb.append(line).append(" ");
                }
                br.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        // System.out.println(sb.toString());

        // clean up data
        String lowercasedata = sb.toString().toLowerCase();
        // System.out.println(lowercasedata);

        String replacedata = lowercasedata.replaceAll("[^a-zA-Z\\s]", "");
        // System.out.println(replacedata);

        String[] wordmap = replacedata.split(" ");

        // System.out.println(Arrays.toString(wordmap));





        Map<String, List<String>> wordMap = new HashMap<>();

        for (int i = 0; i < wordmap.length - 1; i++) {
            String currentword = wordmap[i];
            String nextword = wordmap[i + 1];

            if (!wordMap.containsKey(currentword)) {
                wordMap.put(currentword, new ArrayList<>());
            }

            List<String> nextwords = wordMap.get(currentword);
            nextwords.add(nextword);
        }




        

        Map<String, Map<String, Double>> finalmap = new HashMap<>();

        for (Map.Entry<String, List<String>> entry : wordMap.entrySet()) {
            String currentword = entry.getKey();
            
            List<String> nextwords = entry.getValue();

            int occurence = nextwords.size();

            Map<String, Double> nextProbability = new HashMap<>();

            for (String nextword : nextwords) {
                double frequency = Collections.frequency(nextwords, nextword);
                double countprobability = (double) frequency / occurence;
                nextProbability.put(nextword, countprobability);
            }
            finalmap.put(currentword, nextProbability);
        }

        for (Map.Entry<String, Map<String, Double>> eachset : finalmap.entrySet()) {
            System.out.println(eachset.getKey() + "\n");
            Map<String, Double> printNextWordProb = eachset.getValue();
            String printprob = printNextWordProb.toString().replaceAll("[^a-zA-Z0-9.\\s]", " ");
            System.out.println("\t" + printprob + "\n");
        }

    }
}
