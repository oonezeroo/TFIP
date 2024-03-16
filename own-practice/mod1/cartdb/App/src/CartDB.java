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

public class CartDB {
    private File database;

    // where cartdb is a directory to be used to store user’s cart. If the program is started without specifying the cart database directory, then the program will default to use a directory called db. If this directory does not exist, create it.

    public CartDB(String databaseName) {
        this.database = new File(databaseName);
    }

    
    public File getDatabase() {
        return database;
    }


    public void setDatabase(File database) {
        this.database = database;
    }
    

    public void save(ShoppingCart cart) throws IOException{
        String cartDBfilenName = cart.getUsername() + ".db"; // name of file
        String userCartPath = database.getPath() + File.separator + cartDBfilenName; // pathname of file

        File cartDB = new File(userCartPath); // usernamed cart
        try {
            if (!cartDB.exists()){
                try { // to check folder exit or not first, if no create folder
                    Path path = Paths.get(database.getPath()); // find database folder
                    Files.createDirectory(path); 
                } catch (FileAlreadyExistsException e) {
                    // checking done here but will do nothing
                    System.out.println("Directory already exist");
                }
                cartDB.createNewFile(); // create using usercartpath
            }
            // write data into the new user.db file
            OutputStream os = new FileOutputStream(userCartPath);
            cart.save(os); // refer to shopping cart save
        } catch (IOException e) {
            // TODO: handle exception
            e.printStackTrace();
        }


    }


    public ShoppingCart load(String username) throws IOException{
        String cartName = username + ".db";
        ShoppingCart cart = new ShoppingCart(username);
        for (File cartfile : database.listFiles()){
            if (cartfile.getName().equals(cartName)){
                InputStream is;
                try {
                    is = new FileInputStream(cartfile);
                    cart.load(is);
                } catch (FileNotFoundException e) {
                    // TODO: handle exception
                    e.printStackTrace();
                } 
            }
        }
        return cart;
    }

    public List<String> listUsers(){
        List<String> users = new LinkedList<>();
        for (File cart : database.listFiles()){
            users.add(cart.getName().replace(".db", ""));
        }
        return users;
    }



}
