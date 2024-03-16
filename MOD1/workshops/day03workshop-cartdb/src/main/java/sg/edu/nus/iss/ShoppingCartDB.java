package sg.edu.nus.iss;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.LinkedList;
import java.util.List;

public class ShoppingCartDB {
    // create a file for repo
    private File repository;

    // constructor, takes in repo arg
    public ShoppingCartDB(String _repository) { // will create a new File repo object once there is an arg
        this.repository = new File(_repository);
    }

    
    public File getRepository() {
        return repository;
    }

    public void setRepository(File repository) {
        this.repository = repository;
    }

    public List<String> listUsers(){ 
        List<String> users = new LinkedList<String>();
        for(File cartFile: repository.listFiles()){
            users.add(cartFile.getName().replace(".db", ""));
        }
        return users;
    }

    //get item listed out from the database
    public ShoppingCart load(String username){
        String cartName = username + ".db"; // need to know cart name using username
        ShoppingCart cart = new ShoppingCart(username); // load the data from file back to a shopping cart obj again
        for(File cartFile: repository.listFiles()){
            if(cartFile.getName().equals(cartName)){ // find the name
                InputStream is; //init with not value
                try {
                    is = new FileInputStream(cartFile); // File input stream is used to read from a file
                    cart.load(is); // read line by line add to hashset
                } catch (FileNotFoundException e) {
                    e.printStackTrace();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
        return cart; // what is retrieved from the file
    }


    public void save(ShoppingCart cart) throws IOException { // save 
        // construct db file based on the username
        String cartDBfilename = cart.getUsername() + ".db"; // how to name the file, username.db
        String savedbLocation = repository.getPath() // where to save the file to using getPath
                + File.separator + cartDBfilename; // Path/File separator/filename

        File cartDB = new File(savedbLocation); // create new FILE for the cartdb to be saved
        OutputStream os = null; // Writing to a text file so it's OUTPUTSTREAM again
        try{
            if(!cartDB.exists()){ // if cartdb doesn't exist
                try{
                    Path p = Paths.get(repository.getPath()); // get path
                    Files.createDirectory(p); // create a new dir
                }catch(FileAlreadyExistsException e){
                    System.err.println("File already exists: " + e.getMessage());
                }
                cartDB.createNewFile(); // create file
            }

            os = new FileOutputStream(savedbLocation);  // new file output stream to the external txt file
            cart.save(os); // the stream os param in shopcart save method! it's calling it here
        }catch(IOException e){
            e.printStackTrace();
        }finally{
            os.flush(); 
            os.close();
        }
    }

    
    
}