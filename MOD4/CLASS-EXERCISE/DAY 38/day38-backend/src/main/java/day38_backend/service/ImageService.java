package day38_backend.service;

import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Stream;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.util.FileSystemUtils;
import org.springframework.web.multipart.MultipartFile;

import day38_backend.model.ImageData;
import day38_backend.repo.ImageRepo;
import day38_backend.repo.S3repo;

@Service
public class ImageService {
    

    @Autowired
    private ImageRepo repo;

    @Autowired
    private S3repo s3repo;

    
    public String saveImageToSQL(InputStream is, String contentType ){
        String pic_id = UUID.randomUUID().toString().substring(0, 8);
        repo.saveToSQL(pic_id, is, contentType);
        return pic_id;

    }



    // Additional: upload files and save to a local dir "uploads" within the application
    public final Path fileUpload = Paths.get("uploads");
    public void initDirectory() throws IOException{
        Files.createDirectories(fileUpload);
    }

    // save to local directory
    public void save(MultipartFile file) throws IOException{
        Files.copy(file.getInputStream(), this.fileUpload.resolve(file.getOriginalFilename()));
    }

    public Stream<Path> loadAll() throws IOException{ // maxDepth is to ignore the rest of the dir, and only look for that folder
        return Files.walk(this.fileUpload, 1).filter(path -> !path.equals(this.fileUpload)).map(this.fileUpload::relativize); // the filter returns as a String
    }

   

    public Resource loadFile(String filename) {
        Path file = this.fileUpload.resolve(filename);
        Resource resource;
        try {
            resource = new UrlResource(file.toUri());

            // if (resource.exists() || resource.isReadable()) {
            //     return resource;
            // } else {
            //     // throw custom exception
            //     throw new RuntimeException("Problem reading from file...");
            // }
        } catch (MalformedURLException e) {
            // e.printStackTrace();
            throw new RuntimeException("Problem reading from file...");
        }
        return resource;  

        
    }

    public void deleteAllFiles(){
        FileSystemUtils.deleteRecursively(fileUpload.toFile());
    }


    public Optional<ImageData> getPicById(String pic_id){
        return repo.getPicture(pic_id);
    }


    public String saveToS3(MultipartFile uploadFile){
        return s3repo.saveToS3(uploadFile);
    }

}
