package comstore.projectbe.repo;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import java.util.List;
import java.util.Optional;

import javax.sql.DataSource;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.jdbc.support.rowset.SqlRowSet;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.web.multipart.MultipartFile;

import comstore.projectbe.model.Upload;


@Repository
public class WebcamRepo {

    @Autowired
    private DataSource dataSource;

    @Autowired
    private JdbcTemplate template;

    private static final String SAVE_TO_SQL = """
            insert into images (id, name, comments, image)
            values (?, ?, ?, ?)
            """;

    private static final String GET_BY_ID = """
            select * from images where id = ?
            """;

    private static final String GET_ALL ="""
            select * from images
            """;   
private static final String GET_ONE ="""
                select * from images where id = ?
                """;  
           

    public String uploadFile( String id, String name, String comments, MultipartFile image) throws SQLException, IOException {
        try (Connection con = dataSource.getConnection();
                PreparedStatement pstmt = con.prepareStatement(SAVE_TO_SQL)) {
            InputStream is = image.getInputStream();
            pstmt.setString(1, id);
            pstmt.setString(2, name);
            pstmt.setString(3, comments);
            pstmt.setBinaryStream(4, is, image.getSize());
            pstmt.executeUpdate();
        }
        System.out.println("uploaded successfully");

        return "inserted on mysql db";
    }

    // public Optional<Upload> getUploadById(String id){
    //     return template.query(GET_BY_ID, (ResultSet rs) -> {
    //         if(!rs.next())
    //             return Optional.empty();
    //             final Upload up = Upload.populate(rs);
    //             return Optional.of(up);
    //      },  id
         
    //      ); 
        
    // }


    public List<Upload> getAllUpload(){
        return template.query(GET_ALL, new ResultSetExtractor<List<Upload>>() {
            @Override
            public List<Upload> extractData(@SuppressWarnings("null") ResultSet rs) throws SQLException {
                List<Upload> Uploads = new ArrayList<>();
                while (rs.next()) {
                    Upload up = new Upload();
                    up.setId(rs.getString("id"));
                    up.setName(rs.getString("name"));
                    up.setComments(rs.getString("comments"));
                    up.setImage(rs.getBytes("image"));
                    Uploads.add(up);
                }
                return Uploads;
            }
        });
}

public Upload getUploadByID(String id){
    return template.query(GET_ONE, (ResultSet rs) -> {
        if (rs.next()) { // Check if there is at least one row
            Upload up = new Upload();
            up.setId(rs.getString("id"));
            up.setName(rs.getString("name"));
            up.setComments(rs.getString("comments"));
            up.setImage(rs.getBytes("image"));
            return up;
        } else {
            // Handle case where no rows were found
            return null; // or throw an exception
        }
    }, id);
}

}
