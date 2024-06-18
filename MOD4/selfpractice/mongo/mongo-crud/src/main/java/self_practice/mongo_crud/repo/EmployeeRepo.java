package self_practice.mongo_crud.repo;

import java.util.HashMap;
import java.util.List;
import java.util.Map;


import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Repository;
import org.springframework.web.multipart.MultipartFile;

import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.model.CannedAccessControlList;
import com.amazonaws.services.s3.model.ObjectMetadata;
import com.amazonaws.services.s3.model.PutObjectRequest;
import com.amazonaws.services.s3.model.PutObjectResult;
import com.mongodb.client.result.DeleteResult;
import com.mongodb.client.result.InsertOneResult;
import com.mongodb.client.result.UpdateResult;

import self_practice.mongo_crud.model.Emoployee;

@Repository
public class EmployeeRepo {

    @Autowired
    private MongoTemplate template;

    @Autowired 
    private AmazonS3 s3;

    private static final String collectionName = "employees";


    public Boolean save(String firstname, String lastname, String email, MultipartFile uploadFile){

        // String _id = UUID.randomUUID().toString().substring(0, 12);
        ObjectId id = new ObjectId();
        String _id = id.toString();
      
        try {
        Map<String, String> userData = new HashMap<>();

        userData.put("name", firstname.toString());
        userData.put("fileName", uploadFile.getOriginalFilename());

        ObjectMetadata metadata = new ObjectMetadata();
        metadata.setContentType(uploadFile.getContentType());
        metadata.setContentLength(uploadFile.getSize());
        metadata.setUserMetadata(userData);

      
        PutObjectRequest putRequest = new PutObjectRequest("crudmongo", "%s".formatted(_id), uploadFile.getInputStream(), metadata);
            
        putRequest.withCannedAcl(CannedAccessControlList.PublicRead);

        PutObjectResult result = s3.putObject(putRequest);

        System.out.println("Image has been uploaded to S3: " + result);

        } catch (Exception e) {
           e.printStackTrace();
        }

        try {
            String profilepic = ("https://crudmongo.sgp1.cdn.digitaloceanspaces.com/").concat(_id);

            Emoployee emoployee = new Emoployee(_id, firstname, lastname, email, profilepic);
        
            template.insert(emoployee, collectionName);

            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }       

    }


    public List<Emoployee> findAll(){
        Query query = new Query();
        return template.find(query, Emoployee.class, collectionName);
    }

    public List<Emoployee> findById(String id) {
        Query query = new Query(Criteria.where("_id").is(id));
        return template.find(query, Emoployee.class, collectionName);
    }


    public Boolean deleteById(String id) {
        System.out.println(id);
        Query query = new Query(Criteria.where("_id").is(id));
        DeleteResult result = template.remove(query, Emoployee.class, collectionName);
        System.out.println(result);
        return result.getDeletedCount() > 0;
    }

    public Boolean updateByID(String id, String firstname, String lastname, String email ) {
        Query query = new Query(Criteria.where("_id").is(id));
        Update update = new Update().set("firstname", firstname)
                                    .set("lastname", lastname)
                                    .set("email", email);
        UpdateResult result = template.updateFirst(query,update, collectionName);
        return result.getModifiedCount() > 0;
    }




    
}
