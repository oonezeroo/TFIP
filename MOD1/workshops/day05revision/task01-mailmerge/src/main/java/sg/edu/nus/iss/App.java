package sg.edu.nus.iss;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.LinkedList;
import java.util.List;

public class App {
    public static void main(String[] args) {
        try {
            String csvFile = args[0];
            System.out.println("csvfile :" + csvFile);
            String mailmergeFile = args[1];
            System.out.println("mailmerge: " + mailmergeFile);

            List<Mailmerge> extractedCsv = load(csvFile);
            System.out.println("Mailmerge magic happening...\n\n");
            searchAndReplace(extractedCsv, mailmergeFile);
        } catch (IndexOutOfBoundsException e) {
            e.printStackTrace();
        }

    }

    private static String searchAndReplace(List<Mailmerge> merge, String template) {
        String templateContent = readMailmergeTxt(template);

        for (Mailmerge m : merge) {
            String firstName = m.getFirst_name();
            String address = m.getAddress();
            String years = m.getYears();
            String mailmerged = templateContent;
            mailmerged = mailmerged.replace("__address__", address + "\n\n");
            mailmerged = mailmerged.replace("__first_name__", firstName);
            mailmerged = mailmerged.replace("__years__", years);
            System.out.println(mailmerged);
        }

        return "";
    }

    private static synchronized String readMailmergeTxt(String mailmergeFile) {
        try {
            Path txtPath = Paths.get(mailmergeFile);
            List<String> allLines = Files.readAllLines(txtPath, StandardCharsets.UTF_8);
            StringBuilder strBuilder = new StringBuilder();

            for (String line : allLines) {
                int commaIndex = line.indexOf(',');
                if (commaIndex != -1) {
                    line = line.substring(0, commaIndex + 1) + "\n\n";
                }

                int periodIndex = line.lastIndexOf('.');
                if (periodIndex != -1) {
                    line = line.substring(0, periodIndex + 1) + "\n\n";
                }

                strBuilder.append(line).append("\n");
            }

            // System.out.println(strBuilder.toString());
            return strBuilder.toString();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return "";
    }

    private static List<Mailmerge> load(String path) {
        List<Mailmerge> mailmerges = new LinkedList<>();
        try {
            BufferedReader br = new BufferedReader(new FileReader(path));
            String line;

            while ((line = br.readLine()) != null) {
                String[] strArr = line.split(",");
                // System.out.println(Arrays.toString(strArr));

                strArr[2] = strArr[2].replace("\\n", "\n");

                Mailmerge m = new Mailmerge(strArr[0], strArr[2], strArr[3]);
                mailmerges.add(m);

            }
            br.close();
            mailmerges.removeFirst();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return mailmerges;

    }
}