package sg.edu.nus.iss;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;

public class ShoppingCart {

    private static HashSet<String> contents  = new HashSet<>(); // add items with uniqueness to this hashset
    private String username; // need username to associate those cart in database

    public ShoppingCart(String _username){ // constructpr taking in username input as variable
        this.username = _username;
    }

    public List<String> getContents() {
        List<String> list = new LinkedList<String>(contents); // create linkedlist from the contents of hashset
        return list; // list the record of items
    }

    public String getUsername() {
        return username;
    }
    public void setUsername(String username) {
        this.username = username;
    }

    public void add(String item) {
        if(this.contents.contains(item))
            return; // if hashset already has the item, return with no actions
        this.contents.add(item); // else add it to hashset
    }

    public void remove(int index) {
        if(index < contents.size()) // if the index is valid
            contents.remove(index); // remove 
    }


    // within plain java object in shoppingcart.java

    //READING PROCESS
    //load values from the file back to java code
    //translate these values
    public void load(InputStream is) throws IOException{ // ALWAYS USE 
        String item; // declare without value first for use later
        InputStreamReader reader = new InputStreamReader(is); // still in buffer format, cannot read yet
        BufferedReader br = new BufferedReader(reader); // use line/buffer reader to decode
        while((item = br.readLine()) != null){ // loop line by line from buffer
            contents.add(item); // if there is data add it in
        }
        br.close(); 
        reader.close(); // must close to release back all resources
    }

    
// WRITE TO OUTPUT STREAM using bufferwriter
    public void save(OutputStream os){ // WRITE WHATS IN THE CART TO OUTPUT STREAM
        OutputStreamWriter writer = new OutputStreamWriter(os);
        BufferedWriter bw = new BufferedWriter(writer); // write bit, feed abit
        try{
            for(String item: contents){ // loop while the cart
                try{
                    bw.write(item); // write the item
                    bw.newLine(); // write to new line
                }catch(Exception e){
                    e.printStackTrace();
                }
            } // what if it throws exception here
        }finally{ // flush and close
            try{
                writer.flush();
                bw.flush();
                writer.close();
                bw.close();
            }catch(Exception e){
                e.printStackTrace();
            }
        }
        
    }


}