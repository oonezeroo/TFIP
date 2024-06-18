package self_practice.mongo_crud.svc;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.amazonaws.services.s3.model.CannedAccessControlList;
import com.amazonaws.services.s3.model.ObjectMetadata;
import com.amazonaws.services.s3.model.PutObjectRequest;
import com.amazonaws.services.s3.model.PutObjectResult;
import com.mongodb.client.result.DeleteResult;
import com.mongodb.client.result.UpdateResult;

import self_practice.mongo_crud.model.Emoployee;
import self_practice.mongo_crud.repo.EmployeeRepo;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepo repo;

    public Boolean save(String firstname, String lastname, String email, MultipartFile uploadFile) {
        return repo.save(firstname, lastname, email, uploadFile);
    }

    public List<Emoployee> findAll() {
        return repo.findAll();
    }

    public List<Emoployee> findById(String id) {
        return repo.findById(id);
    }

    public Boolean deleteById(String id) {
        return repo.deleteById(id);
    }

    public Boolean updateByID(String id, String firstname, String lastname, String email) {
        return repo.updateByID(id, firstname, lastname, email);
    }

}
