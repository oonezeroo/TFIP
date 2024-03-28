package ibf2023.day13addressbook;


import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.StringReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;

import ibf2023.day13addressbook.controller.AddressBookController;
import ibf2023.day13addressbook.model.Addressbook;
import jakarta.json.Json;
import jakarta.json.JsonObject;
import jakarta.json.JsonReader;



public class Contacts {

    @Autowired
    AddressBookController addressBookController;

    public ResponseEntity<String> saveContact(String id, Addressbook addressbook) throws IOException{
        String fileName = id;
        String dirPath = Day13addressbookApplication.getDataDirPath();
        String dataDir = dirPath + File.separator + fileName;
        File contactFile = new File(dataDir);

       
        if (!contactFile.exists()) {
            contactFile.createNewFile();
        }

       
        BufferedWriter bw = new BufferedWriter(new FileWriter(contactFile));
        bw.write(addressbook.toString());
        bw.flush();
        bw.close();
        
        return ResponseEntity.ok("Created");
    }


    public ResponseEntity<Addressbook> getContact(String id) throws IOException{
        String fileName = id;
        String dirPath = Day13addressbookApplication.getDataDirPath();
        String dataDir = dirPath + File.separator + fileName;
        File contactFile = new File(dataDir);

        if (!contactFile.exists()) {
            
            return new ResponseEntity<Addressbook>(HttpStatus.NOT_FOUND);
        }
        BufferedReader reader = new BufferedReader(new FileReader(contactFile));
        String line = "";
        StringBuilder sb = new StringBuilder();
        while ( (line = reader.readLine()) != null) {
            sb.append(line);   
        }
        reader.close();
        String retrievedData = sb.toString();
        System.out.println(retrievedData);
        Addressbook addressbook = jsonToObject(retrievedData);
        
        return ResponseEntity.ok().body(addressbook);
    }

    public Addressbook jsonToObject(String jsonString){
        JsonReader reader = Json.createReader(new StringReader(jsonString));
        JsonObject j = reader.readObject();
        System.err.println(j.toString() + "jsonstrin");
        System.out.println(j.getString("id") + "iddddddd");
        long epochDate = j.getJsonNumber("birthDate").longValue();

        Addressbook addressbook = new Addressbook(j.getString("id"), 
                                                  j.getString("name"), 
                                                  j.getString("email"), 
                                                  j.getString("phoneNumber"), 
                                                  new Date(epochDate));
        System.out.println(addressbook.toString() + "contact from dbbbbb");
        return addressbook;
    }


    public List<String> getListOfFilePaths(){
        List<String> listOfFilePaths = new LinkedList<>();
        String dirPath = Day13addressbookApplication.getDataDirPath();
        File folder = new File(dirPath);
        for (File file : folder.listFiles()) {
            String filename = file.getName();
            listOfFilePaths.add(filename);
        }
    return listOfFilePaths;
}
}
