package ibf2023.day13addressbook.model;

import java.security.SecureRandom;
import java.util.Date;
import java.util.Random;

import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import ibf2023.day13addressbook.Contacts;
import jakarta.json.Json;
import jakarta.json.JsonObject;
import jakarta.json.JsonObjectBuilder;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class Addressbook {

    private String id;

    @NotEmpty(message = "cannot be empty")
    @Size(min = 3, max = 64, message = "min 3 char, max 64 char")
    private String name;

    @NotEmpty(message = "cannot be empty")
    @Email(message = "insert a valid email")
    private String email;

    @NotNull(message = "cannot be empty")
    @Size(min = 7, message = "min 7 digits")
    @Pattern(regexp = "(8|9)[0-9]{6}", message = "must start from 8 or 9")
    private String phoneNumber;

    @Past(message = "cannot be present or future")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @NotNull(message = "cannot be empty")
    private Date birthDate;


    

    public Addressbook() {
        if (id == null) {
            this.id = generateRandomId();
        }
    }


    public Addressbook(String id, String name, String email, String phoneNumber, Date birthDate) {
        if (id == null) {
            this.id = generateRandomId();
        }
        this.id = id;
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.birthDate = birthDate;
    }

    public static String generateRandomId(){
        String CHARACTERS = "abcdefghijklmnopqrstuvwxyz123456789";
        Random rand = new SecureRandom();
        StringBuilder sb = new StringBuilder(8);
        for (int i = 0; i < 8; i++) {
            int randomIndex = rand.nextInt(CHARACTERS.length());
            sb.append(CHARACTERS.charAt(randomIndex));
        }
        return sb.toString();
    }




    public String getId() {
        return id;
    }


    public void setId(String id) {
        this.id = id;
    }


    public String getName() {
        return name;
    }


    public void setName(String name) {
        this.name = name;
    }


    public String getEmail() {
        return email;
    }


    public void setEmail(String email) {
        this.email = email;
    }


    public String getPhoneNumber() {
        return phoneNumber;
    }


    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }


    public Date getBirthDate() {
        return birthDate;
    }


    public void setBirthDate(Date birthDate) {
        this.birthDate = birthDate;
    }


    @Override
    public String toString() {

        ObjectMapper mapper = new ObjectMapper();
        String objectToString = "";
        try {
            objectToString = mapper.writeValueAsString(this);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
        return objectToString;
    }


   

    
}
