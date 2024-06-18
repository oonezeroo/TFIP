package comstore.projectbe.controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Base64;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import javax.swing.text.html.Option;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import comstore.projectbe.model.Upload;
import comstore.projectbe.service.WebcamService;
import jakarta.json.Json;
import jakarta.json.JsonArrayBuilder;
import jakarta.json.JsonObject;
import jakarta.json.JsonObjectBuilder;

@Controller
@RequestMapping("/api")
@CrossOrigin
public class UploadController {
    

    @Autowired
    private WebcamService service;

    @PostMapping("/upload")
    public ResponseEntity<String> saveToDB(@RequestPart MultipartFile image, @RequestPart String name, @RequestPart String comments) throws IOException, SQLException{
        try {
            service.saveToSQL(image, name, comments);
            JsonObjectBuilder json = Json.createObjectBuilder().add("message", "insert into db successfully");
            return ResponseEntity.ok().body(json.build().toString());
        } catch (IOException e) {
            e.printStackTrace();
            JsonObjectBuilder json = Json.createObjectBuilder().add("error", "fail to insert into db successfully");
            return ResponseEntity.badRequest().body(json.build().toString());
        } catch (SQLException e) {
            e.printStackTrace();
            JsonObjectBuilder json = Json.createObjectBuilder().add("error", "fail to insert into db successfully due to sql");
            return ResponseEntity.badRequest().body(json.build().toString());
        }
    }

    
    private static final String BASE64_PREFIX_DECODER = "data:image/png;base64,";

    // @GetMapping("/upload/{id}")
    // public ResponseEntity<String> getUpload(@PathVariable String id){
    //     Optional<Upload> opt = service.getById(id);
    //     Upload up = opt.get();
    //     String encodedString = Base64.getEncoder().encodeToString(up.getImage());
    //     JsonObject payload = Json.createObjectBuilder()
    //                             .add("id", up.getId())
    //                             .add("name", up.getName())
    //                             .add("comments", up.getComments())
    //                             .add("image", BASE64_PREFIX_DECODER + encodedString)
    //                             .build();
    //     return ResponseEntity.ok(payload.toString());
    // }

    @GetMapping("/list")
    public ResponseEntity<String> getUpload(){
       List<Upload> opt = service.getAll();
       JsonArrayBuilder arr = Json.createArrayBuilder();
      
        for (Upload up : opt) {
            String encodedString = Base64.getEncoder().encodeToString(up.getImage());
        JsonObject payload = Json.createObjectBuilder()
                                .add("id", up.getId())
                                .add("name", up.getName())
                                .add("comments", up.getComments())
                                .add("image", BASE64_PREFIX_DECODER + encodedString)
                                .build();
                         arr.add(payload);
        }

        
        return ResponseEntity.ok(arr.build().toString());
    }

    @GetMapping("/list/{id}")
    public ResponseEntity<String> getOneById(@PathVariable String id) throws JsonProcessingException{
       
        Upload up = service.getOne(id);
        String encodedString = Base64.getEncoder().encodeToString(up.getImage());
        JsonObject payload = Json.createObjectBuilder()
                                .add("id", up.getId())
                                .add("name", up.getName())
                                .add("comments", up.getComments())
                                .add("image", BASE64_PREFIX_DECODER + encodedString)
                                .build();
                        
        
        return ResponseEntity.ok().body(payload.toString());
    }


}
