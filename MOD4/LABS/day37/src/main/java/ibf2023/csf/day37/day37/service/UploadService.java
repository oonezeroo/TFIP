package ibf2023.csf.day37.day37.service;

import java.io.IOException;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.model.CannedAccessControlList;
import com.amazonaws.services.s3.model.ObjectMetadata;
import com.amazonaws.services.s3.model.PutObjectRequest;
import com.amazonaws.services.s3.model.PutObjectResult;

@Service
public class UploadService {
    

    @Autowired
    private AmazonS3 s3;

    public String upload(MultipartFile file) throws IOException{

        // user metadata as long as it's string
        Map<String, String> userData= new HashMap<>();
        userData.put("upload-timestamp", (new Date()).toString());
        userData.put("name", "eggwhite");
        userData.put("filename",file.getOriginalFilename());


        ObjectMetadata metadata = new ObjectMetadata();
        metadata.setContentType(file.getContentType());
        metadata.setContentLength(file.getSize());
        metadata.setUserMetadata(userData);

        String key = UUID.randomUUID().toString().substring(0, 8);


        // bucket name, ket, input stream, metadata
        PutObjectRequest putRequest = new PutObjectRequest("day37-fu", key, file.getInputStream(), metadata);


        // make it accessible publicly, if dont add this if dont want public and would require key to access
        putRequest = putRequest.withCannedAcl(CannedAccessControlList.PublicRead);

        // PutObjectResult result = 
        s3.putObject(putRequest);

        return s3.getUrl("day37-fu", key).toString();
    }


    
}
