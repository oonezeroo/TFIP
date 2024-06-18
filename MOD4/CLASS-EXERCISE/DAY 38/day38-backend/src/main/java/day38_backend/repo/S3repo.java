package day38_backend.repo;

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
public class S3repo {
    

    @Autowired
    private AmazonS3 s3;

    public String saveToS3(MultipartFile uploadFile){
        String id = UUID.randomUUID().toString().substring(0, 8);

        try {
        Map<String, String> userData = new HashMap<>();

        userData.put("name", "Anya");
        userData.put("fileName", uploadFile.getOriginalFilename()); // incase filename is duplicated can be issue so key can include uuid

        ObjectMetadata metadata = new ObjectMetadata();
        metadata.setContentType(uploadFile.getContentType());
        metadata.setContentLength(uploadFile.getSize());
        metadata.setUserMetadata(userData);

      
        PutObjectRequest putRequest = new PutObjectRequest("day38", "%s".formatted(id), uploadFile.getInputStream(), metadata);
            
        putRequest.withCannedAcl(CannedAccessControlList.PublicRead);

        PutObjectResult result = s3.putObject(putRequest);

        System.out.println(">>>> PutObjResult: " + result.getMetadata().toString());
        } catch (Exception e) {
           e.printStackTrace();
        }

        return id;

    }



}
