package pastyearpaper.archieve_backend.repo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Repository;

import pastyearpaper.archieve_backend.model.Uploader;

@Repository
public class UploaderRepo {

    @Autowired
    private MongoTemplate template;

    private static final String mongoCollectionName = "archive";

    public Boolean saveUploadToMongo(Uploader uploadData){
        try {
            template.insert(uploadData, mongoCollectionName);
            System.out.println("Data uploaded to Mongo successfully");
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Uploader> getRecord(String id){
        Query query = new Query(Criteria.where("_id").is(id));
        return template.find(query, Uploader.class,mongoCollectionName);
    }

    public List<Uploader> getAll(){
        Query query = new Query();
        return template.find(query, Uploader.class, mongoCollectionName);
    }
    
}
