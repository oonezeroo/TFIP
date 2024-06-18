package comstore.projectbe.model;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Arrays;

public class Upload {
    

    private String id;
    private String name;
    private String comments;
    private byte[] image;
    
    
    public Upload() {
    }


    public Upload(String id, String name, String comments, byte[] image) {
        this.id = id;
        this.name = name;
        this.comments = comments;
        this.image = image;
    }


    public String getId() {
        return id;
    }


    public void setId(String id) {
        this.id = id;
    }


    public String getName() {
        return name;
    }


    public void setName(String name) {
        this.name = name;
    }


    public String getComments() {
        return comments;
    }


    public void setComments(String comments) {
        this.comments = comments;
    }


    public byte[] getImage() {
        return image;
    }


    public void setImage(byte[] image) {
        this.image = image;
    }


   
    public  Upload populate(ResultSet rs) throws SQLException {
        Upload up = new Upload();
        up.setId(rs.getString("id"));
        up.setName(rs.getString("name"));
        up.setComments(rs.getString("comments"));
        up.setImage(rs.getBytes("image"));
        return up;
    }


    

    
    

    
}
