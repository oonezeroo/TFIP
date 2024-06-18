package ibf2023.csf.day37.day37.controller;


import javax.management.RuntimeErrorException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;

import ibf2023.csf.day37.day37.service.UploadService;



@Controller
@RequestMapping
public class UploadController {

    @Autowired
    private UploadService uploadSvc;


    @PostMapping(path="/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ModelAndView postUpload(@RequestPart String title, @RequestPart String description, @RequestPart MultipartFile mypic) {
        ModelAndView mav = new ModelAndView();

        try {
            String url = uploadSvc.upload(mypic);
            
            mav.addObject("url", url);

        } catch (Exception e) {
            e.printStackTrace();
        }


        mav.setViewName("upload");
        mav.addObject("title", title);
        mav.addObject("description", description);
        mav.addObject("originalFilename", mypic.getOriginalFilename());
        mav.addObject("size", mypic.getSize());
        mav.addObject("contenttype", mypic.getContentType());
        
        return mav;
    }
    
    
}
