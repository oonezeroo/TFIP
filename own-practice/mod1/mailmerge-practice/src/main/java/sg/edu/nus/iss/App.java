package sg.edu.nus.iss;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.LinkedList;
import java.util.List;

public class App {
    public static void main(String[] args) {
        String csvFile = args[0];
        String templateFile = args[1];

        try {
            List<Mailmerge> readcsv = load(csvFile);
            searchReplace(readcsv, templateFile);

        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }

    }

    // search and replace
    public static void searchReplace(List<Mailmerge> merge, String templateFile) {
        String template = readTemplate(templateFile);
        for (Mailmerge m : merge) {
            String fname = m.getFirstName();
            String add = m.getAddress();
            String yrs = m.getYears();

            template = template.replace("__address__", add);
            template = template.replace("__first_name__", fname);
            template = template.replace("__years__", yrs);

            System.out.println(template);
        }
    }

    // read the template file
    public static String readTemplate(String templateFile) {
        Path path = Paths.get(templateFile);
        StringBuilder sb = new StringBuilder();
        try {
            List<String> allLines = Files.readAllLines(path);
            

            for (String line : allLines) {
                sb.append(line).append("\n\n");
            }
            // System.out.println(sb);
           


        } catch (IOException e) {
            e.printStackTrace();
        }
        return sb.toString();
    }

    public static List<Mailmerge> load(String path) throws FileNotFoundException {
        // read csv
        BufferedReader br = new BufferedReader(new FileReader(path));
        String line = "";
        String[] lines = null;
        List<Mailmerge> mailmerges = new LinkedList<>();
        try {
            while ((line = br.readLine()) != null) {
                lines = line.split(",");
                // replace literal char to \n
                lines[2] = lines[2].replace("\\n", "\n");
                // System.out.println(Arrays.toString(lines));

                // use the mailmerge object to store the values for the variable
                Mailmerge m = new Mailmerge(lines[0], lines[2], lines[3]);
                // add object into linkedlist
                mailmerges.add(m);
            }

            mailmerges.removeFirst();

        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                br.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return mailmerges;
    }

}
