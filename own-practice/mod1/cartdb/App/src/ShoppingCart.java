import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

public class ShoppingCart {
    private Set<String> content = new HashSet<>();
    private String username;

    

     public ShoppingCart(String username) {
        this.username = username;
    }

    public List<String> getContent() {
        List<String> list = new LinkedList<>(content);
        return list;
    }

    public void setContent(Set<String> content) {
        this.content = content;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void add(String item){
        
            if (content.contains(item)){
                return;
            } else {
                content.add(item);
            }

        
     }

     public void delete(int index){
        if (index <= content.size()){
            content.remove(index);
        }
     }

     public void save(OutputStream os){
        OutputStreamWriter osWriter = new OutputStreamWriter(os);
        BufferedWriter bw = new BufferedWriter(osWriter);
        try {
            for (String item : content) {
                bw.write(item);
                bw.newLine();
            }
        } catch (IOException e) {
            // TODO: handle exception
            e.printStackTrace();
        }finally{
            try {
                osWriter.flush();
                bw.flush();

                osWriter.close();
                bw.close();
            } catch (IOException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
        }
     }

     public void load(InputStream is) throws IOException{
        String item;
        InputStreamReader reader = new InputStreamReader(is);
        BufferedReader br = new BufferedReader(reader);
        while((item = br.readLine()) != null ) {
            content.add(item);
        }
        br.close();
        reader.close();
     }



  

}
