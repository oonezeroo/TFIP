package day38_backend.controller;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;


import day38_backend.service.ImageService;
import day38_backend.exception.ReponseMessage;



;

@Controller
@RequestMapping
public class UploadController {
    

    @Autowired
    private ImageService service;


    // saving to DB
    @PostMapping(path="/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ModelAndView postFileToSQL(@RequestPart MultipartFile myfile, @RequestPart String comments) throws IOException{
        
        ModelAndView mav = new ModelAndView("picturefile");
        
        System.out.println("myfile >>>>" + myfile.getInputStream().toString());
        System.out.println("myfile >>>>" + myfile.getOriginalFilename());
        System.out.println("myfile >>>>" + myfile.getSize());
        
        service.saveImageToSQL(myfile.getInputStream(), comments);

        mav.addObject("comments", comments);
        
        return mav;
    }

     // additional: 
     @PostMapping(path="/file-upload")
     public ResponseEntity<ReponseMessage> uploadFileToDirectory(@RequestBody MultipartFile file) throws IOException{
         try {
            //  service.save(file);
            service.saveToS3(file);
             String message = "File uploaded successfully";
             return ResponseEntity.status(HttpStatus.OK).body(new ReponseMessage(message));
         } catch (Exception e) {
             String messsage = e.toString();
             return ResponseEntity.status(HttpStatus.EXPECTATION_FAILED).body(new ReponseMessage(messsage));
         }
     }


    @PostMapping(path="/saves3", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ModelAndView saveToS3(@RequestPart MultipartFile myfile, @RequestPart String comments) throws IOException {
        ModelAndView mav = new ModelAndView("picturefile");

        System.out.println(">>>>myfile: " + myfile.getInputStream());
        System.out.println(">>>>myfile: " + myfile.getOriginalFilename());
        System.out.println(">>>>myfile: " + myfile.getSize());
        System.out.println(">>>>myfileGetName: " + myfile.getName());

        

        String resultId = service.saveToS3(myfile);
        System.out.println(">>>>resultid: " + resultId);

        mav.addObject("comments", comments);
        mav.addObject("imageURL", "https://day38.sgp1.digitaloceanspaces.com/" + resultId);

        
        return mav;
    }
    

    
    
    
}
