package practice.file_upload.repo;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.web.multipart.MultipartFile;

import com.amazonaws.services.s3.AmazonS3;

@Repository
public class S3Repo {
    
    @Autowired
    private AmazonS3 s3;


    public void uploadImageToS3(MultipartFile uploadFile){

        try {
            Map<String, String> userData = new HashMap<>();
            

        } catch (Exception e) {
            
        }
        

        
    }
}
