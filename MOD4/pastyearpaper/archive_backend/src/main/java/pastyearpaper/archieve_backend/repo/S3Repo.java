package pastyearpaper.archieve_backend.repo;



import java.io.IOException;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.web.multipart.MultipartFile;

import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.model.CannedAccessControlList;
import com.amazonaws.services.s3.model.ObjectMetadata;
import com.amazonaws.services.s3.model.PutObjectRequest;
import com.amazonaws.services.s3.model.PutObjectResult;


@Repository
public class S3Repo {

    @Autowired
    private AmazonS3 s3;

    public String uploadToS3(MultipartFile uploadFile, String id) throws IOException {

       Map<String, String> userData = new HashMap<>();

       userData.put("date", (new Date().toString()));
       userData.put("fileName", uploadFile.getOriginalFilename());

       ObjectMetadata metadata = new ObjectMetadata();
       metadata.setContentType(uploadFile.getContentType());
       metadata.setContentLength(uploadFile.getSize());
       metadata.setUserMetadata(userData);

       String key = id.concat("-").concat(UUID.randomUUID().toString().substring(0, 8));
     
       PutObjectRequest putRequest = new PutObjectRequest("crudmongo", "%s".formatted(key), uploadFile.getInputStream(), metadata);
           
       putRequest.withCannedAcl(CannedAccessControlList.PublicRead);

       PutObjectResult result = s3.putObject(putRequest);

       System.out.println("Image has been uploaded to S3: " + result);
       
        return s3.getUrl("crudmongo", key).toString();
 
    }

}
