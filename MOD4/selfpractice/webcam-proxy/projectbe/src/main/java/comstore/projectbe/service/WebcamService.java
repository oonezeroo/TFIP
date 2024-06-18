package comstore.projectbe.service;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import javax.swing.text.html.Option;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import comstore.projectbe.model.Upload;
import comstore.projectbe.repo.S3Repo;
import comstore.projectbe.repo.WebcamRepo;

@Service
public class WebcamService {
    

    @Autowired
    WebcamRepo webcamRepo;


    @Autowired
    S3Repo s3repo;


    public String saveToSQL(MultipartFile image, String name, String comments) throws IOException, SQLException{
        String id = UUID.randomUUID().toString().substring(0, 6);
        s3repo.uploadToS3(image, id);
        webcamRepo.uploadFile(id, name, comments, image);
        return "uploaded";
    }

    // public Optional<Upload> getById(String id){
    //     Optional<Upload> opt  = webcamRepo.getUploadById(id);
    //     if (!opt.isPresent()) {
    //         return Optional.empty();
    //     }
    //     return opt;
    // }
    public List<Upload> getAll(){      
        return webcamRepo.getAllUpload();
    }

    public Upload getOne(String id){
        return webcamRepo.getUploadByID(id);
    }

}
