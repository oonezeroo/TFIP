import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.List;

public class FileService {
    List<Integer> stackcount = new ArrayList<>();

    public FileService() {
        this.stackcount = stackcount;
    }

    public List<String> ReadCSV(String fullPathFilename) throws FileNotFoundException {
        // Task 1 - your code here

       
        BufferedReader br = new BufferedReader(new FileReader(fullPathFilename));

        List<String> csvList = new ArrayList<>();

        String line = "";

        int count = 0;
        try {
            while ((line = br.readLine()) != null) {
                stackcount.add(count = count + 1);
                csvList.add(line.concat("\n"));
            }
        } catch (Exception e) {
        } finally {
            try {
                br.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return csvList;
    }

    public void writeAsCSV(String pokemons, String fullPathFilename) throws IOException {
        // Task 1 - your code here
        File writeCSVFile = new File(fullPathFilename);
        FileOutputStream fos = new FileOutputStream(fullPathFilename);
        OutputStreamWriter osw = new OutputStreamWriter(fos);
        BufferedWriter bw = new BufferedWriter(osw);
        if (writeCSVFile.exists()) {
            bw.write(pokemons);
        } else {
            writeCSVFile.createNewFile();
            bw.write(pokemons);
        }

        bw.close();

    }

    public List<Integer> getStackcount() {
        return stackcount;
    }

    public void setStackcount(List<Integer> stackcount) {
        this.stackcount = stackcount;
    }

}
