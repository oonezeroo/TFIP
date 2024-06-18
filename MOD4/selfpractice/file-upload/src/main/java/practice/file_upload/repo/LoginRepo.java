package practice.file_upload.repo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.stereotype.Repository;

import practice.file_upload.models.User;

@Repository
public class LoginRepo {

    @Autowired
    private MongoTemplate template;

    public void newUserSignUp(User user){
    }
    
}
