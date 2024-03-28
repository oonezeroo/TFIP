package nus.edu.iss.day16.controller;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import jakarta.json.Json;
import jakarta.json.JsonObject;


@Controller
@RequestMapping("/home")
public class HomeController {




    @GetMapping("/time")
    @ResponseBody
    public String getTimeAsJson() throws ParseException{
        Date currentDate = new Date();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        String currDate = simpleDateFormat.format(currentDate);
        JsonObject obj = Json.createObjectBuilder().add("time", currDate.toString()).build();
        

        return obj.toString(); 
    }

    @GetMapping("/test")
    // @ResponseBody // for restcontroller
    public ResponseEntity<String> getTestEmployee(){
        JsonObject jEmployee = Json.createObjectBuilder().add("firstName", "Tailor").add("lastName", "Swift").build();


        // return ResponseEntity.status(HttpStatus.CREATED).body(jEmployee.toString()); // code 201

        return ResponseEntity.ok(jEmployee.toString());
    }
}
