package nus.edu.iss.day16.restcontroller;


import java.io.StringReader;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.json.Json;
import jakarta.json.JsonObject;
import jakarta.json.JsonReader;





@RestController
@RequestMapping(path="/api/time", produces=MediaType.APPLICATION_JSON_VALUE)
public class TimeRestController {

    @GetMapping
    public ResponseEntity<String> getTimeAsJson() throws ParseException{
        Date currentDate = new Date();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        String currDate = simpleDateFormat.format(currentDate);
        JsonObject obj = Json.createObjectBuilder().add("time", currDate.toString()).build();
        // format back to yyyy-MM-dd !

        return ResponseEntity.ok(obj.toString());
         // two ways of return entity obj
    }
    

    // payload string comes from the above API function
    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<String> postMethodName(@RequestBody String payload){
        // since payload from above, we use jsonreader to read it

        JsonReader jReader = Json.createReader(new StringReader(payload));
        JsonObject jObject = jReader.readObject();
        System.out.println("payload: " + jObject.toString() + "\n");


        // create new response payload to send response back to client
        JsonObject responsePayload = Json.createObjectBuilder().add("time", jObject).add("status", "unchanged").add("updatedby", "jupitoria").build();


        // we need info header so need multivaluemap
        MultiValueMap<String, String> headers = new LinkedMultiValueMap<>();
        headers.add("jupitoriaPOSTTIMEJSON", ("TESTING only ") + (new Date()).toString());
            
        

        return new ResponseEntity<String>(responsePayload.toString(), headers, HttpStatus.ACCEPTED); // 2nd way of returning entity obj
        // return ResponseEntity.ok("");
    }

}
