package sg.edu.nus.iss.baccarat.server;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import sg.edu.nus.iss.baccarat.FileIO;

public class UsersDb {
    private static final String dataFolderName = "database";
    private File dataBaseFolder;
    private FileIO userDBFileIO;
    private String userInfo;

    public UsersDb() {
        this.dataBaseFolder = new File(dataFolderName);
        this.userDBFileIO = null;
        this.userInfo = userInfo;

    }

    public String getUserInfo() {
        return this.userInfo;
    }

    // check if login user exist
    public String retrieveUserInfo(String username) throws IOException {
        String userDbFileName = username + ".db";
        String savedLocation = dataBaseFolder.getPath() + File.separator + userDbFileName;

        userDBFileIO = new FileIO();
        for (File userDb : dataBaseFolder.listFiles()) {
            if (userDb.getName().equals(userDbFileName)) {
                userInfo = userDBFileIO.readFromFile(savedLocation);
            }
        }
        return userInfo;
    }

    // if login user dont exist, create an account for user in db
    public void writeUsersToDB(String username, String data) throws IOException {
        String usersDBFilename = username + ".db";
        String savedLocation = dataBaseFolder.getPath() + File.separator + usersDBFilename;

        File usersDB = new File(savedLocation);

        if (!usersDB.exists()) {

            Path p = Paths.get(dataBaseFolder.getPath());
            if (!Files.exists(p)) {
                Files.createDirectory(p);
            }

            usersDB.createNewFile();
            System.out.println(username + "\'s account created!");
            System.out.println("Database directory & file location: " + savedLocation);
        } else {

            System.out.println("File already exists: " + savedLocation);
        }
        userDBFileIO.writeToFile(savedLocation, data);

    }

    public void writeUpdatedBalanceToFile(String username, String data) throws IOException {
        String usersDBFilename = username + ".db";
        String savedLocation = dataBaseFolder.getPath() + File.separator + usersDBFilename;

        File usersDB = new File(savedLocation);
        if (usersDB.exists()) {
            userDBFileIO.writeToFile(savedLocation, data);
            System.out.println("Updated balance for " + username + " written to file: " + savedLocation);
        } else {
            System.out.println("User database file does not exist: " + savedLocation);
        }
    }
}
