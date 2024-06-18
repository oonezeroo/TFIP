package pastyearpaper.archieve_backend.svc;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import pastyearpaper.archieve_backend.model.CustomMultipartFile;
import pastyearpaper.archieve_backend.model.Uploader;
import pastyearpaper.archieve_backend.repo.S3Repo;
import pastyearpaper.archieve_backend.repo.UploaderRepo;

@Service
public class UploaderService {

    @Autowired
    private S3Repo s3Repo;

    @Autowired
    private UploaderRepo repo;

    public Optional<String> saveToMongo(String name, String title, String comments, MultipartFile uploadedZip) {
        try {
            ObjectId id = new ObjectId();
            String _id = id.toString();


            List<String> urls = new LinkedList<>();
            List<MultipartFile> files = unZip(uploadedZip);
        
            for (MultipartFile multipartFile : files) {
                String originalFilename = multipartFile.getOriginalFilename();
               if (isValidFilename(originalFilename)) {
                System.out.println(originalFilename + " namesss");
                    String url = s3Repo.uploadToS3(multipartFile, _id);
                    urls.add(url);
                }
            }
            Uploader upload = new Uploader(_id, name, title, comments, urls);
            repo.saveUploadToMongo(upload);
            System.out.println("saved to mongo");
            return Optional.of(_id);
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("failed to save to mongo");
            return Optional.empty();
        }
       
    }

    private boolean isValidFilename(String filename) {
        // Check if the filename is null, starts with a dot, underscore, or any other invalid criteria
        return filename != null && !filename.startsWith(".") && !filename.startsWith("_") && !filename.equalsIgnoreCase(".DS_Store");
    }


// https://www.baeldung.com/java-compress-and-uncompress
public List<MultipartFile> unZip(MultipartFile zipFile){
    List<MultipartFile> files = new LinkedList<>();        

    try (ZipInputStream zis = new ZipInputStream(zipFile.getInputStream())) {
        ZipEntry entry = zis.getNextEntry();
        while (entry != null) {
            if (!entry.isDirectory()) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] buffer = new byte[1024];
                int len;
                while ((len = zis.read(buffer)) > 0) {
                    byteArrayOutputStream.write(buffer, 0, len);
                }

                byte[] bytes = byteArrayOutputStream.toByteArray();
                MultipartFile multipartFile = new CustomMultipartFile(bytes, entry.getName());
                files.add(multipartFile);
            }

            entry = zis.getNextEntry();
        }
    }
    catch (IOException e) {
        e.printStackTrace();
    }

    return files;
}

public List<Uploader> getRecord(String id ){
    return repo.getRecord(id);
}

public List<Uploader> getAll(){
    return repo.getAll();
}

}