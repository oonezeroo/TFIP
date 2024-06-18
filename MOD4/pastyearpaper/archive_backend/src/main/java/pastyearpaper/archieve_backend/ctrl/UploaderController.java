package pastyearpaper.archieve_backend.ctrl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.apache.http.HttpStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import pastyearpaper.archieve_backend.model.Uploader;
import pastyearpaper.archieve_backend.svc.UploaderService;

@Controller
@RequestMapping("/api")
public class UploaderController {

    @Autowired
    private UploaderService service;

    @PostMapping(path="/submit")
    public ResponseEntity<Object> saveToRepo(@RequestPart String name, @RequestPart String title, @RequestPart String comments, @RequestPart MultipartFile file){
     
            try {
               service.saveToMongo(name, title, comments, file);
                Map<String, String> result = new HashMap<>();
                result.put("status", "uploaded");
                return ResponseEntity.ok().body(result);
            } catch (Exception e) {
               
                e.printStackTrace();
                Map<String, String> result = new HashMap<>();
                result.put("error", "failed to save");
                return ResponseEntity.badRequest().body(result);
            }
         
    }

    @GetMapping(path="archive/{id}")
    public ResponseEntity<Object> getRecord(@PathVariable String id){
        List<Uploader> reponse = service.getRecord(id);

        if (!reponse.isEmpty()) {
            return ResponseEntity.ok().body(reponse);
        }
        Map<String, String> error = new HashMap<>();
        error.put("error", "Record not found for the given ID: " + id);
        return ResponseEntity.status(404).body(error);
    }

    @GetMapping(path="/archive")
    public ResponseEntity<Object> getAll(){
        List<Uploader> reponse = service.getAll();
        if (!reponse.isEmpty()) {
            return ResponseEntity.ok().body(reponse);
        }
        Map<String, String> error = new HashMap<>();
        error.put("error", "Record not found for the given ID: ");
        return ResponseEntity.status(404).body(error);
    }
    
}
