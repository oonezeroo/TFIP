package sg.edu.nus.iss.baccarat.server;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import sg.edu.nus.iss.baccarat.FileIO;

public class CardsDb {
    private static final String defaultDBfolder = "database";
    private File dataBaseFolder;
    private FileIO cardDBFileIO;

    public CardsDb() {
        this(defaultDBfolder);
    }

    public CardsDb(String _dataBaseFolder) {
        this.dataBaseFolder = new File(_dataBaseFolder);
        this.cardDBFileIO = new FileIO();
    }

    // write the newly generated cards to db
    public void writeCardsToDB(CardsGenerator allCards) throws IOException {
        String cardsDBfilename = "cards.db";
        String savedLocation = dataBaseFolder.getPath() + File.separator + cardsDBfilename;
        System.out.println("database dir & file location: " + savedLocation);
        File cardsDB = new File(savedLocation);
        OutputStream os = null;
        try {
            if (!cardsDB.exists()) {
                try {
                    Path p = Paths.get(dataBaseFolder.getPath());
                    Files.createDirectory(p);
                } catch (FileAlreadyExistsException e) {
                    System.err.println("File already exists: " + e.getMessage());
                }
                cardsDB.createNewFile();
            }
            os = new FileOutputStream(savedLocation);
            allCards.saveCardsToDB(os);
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            os.flush();
            os.close();
        }
    }

    // retrieved the cards from db saved earlier
    public String getCardsFromFile() throws IOException {
        String cardsDBfilename = "cards.db";
        String savedLocation = dataBaseFolder.getPath() + File.separator + cardsDBfilename;
        return cardDBFileIO.readFromFile(savedLocation);
    }
}
