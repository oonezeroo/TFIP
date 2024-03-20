package nus.edu.iss.practicetest.model;

import java.util.Date;

import java.util.UUID;

import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.json.Json;
import jakarta.json.JsonObject;
import jakarta.json.JsonObjectBuilder;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;


public class Todo {

    // fields
    @NotNull
//    @Pattern(regexp = "[0-9a-fA-F]{1,50}", message = "UUID max length is 50")
    private UUID id;

    @NotEmpty(message = "Cannot be empty")
    @Size(min = 10, max = 50, message = "min 10 char, max 50 char")
    private String name;

    @Size(max = 255, message = "max 255 char")
    @NotEmpty(message = "cannot be empty")
    private String description;

    @FutureOrPresent(message = "must be present or future")
    @NotNull(message = "cannot be empty")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date due_date;

    @NotEmpty(message = "cannot be empty")
    private String priority_level;

    @NotEmpty(message = "cannot be empty")
    private String status;

    private Date created_at;
    private Date updated_at;
 

    // constructors
    public Todo() {
        this.id = UUID.randomUUID();
        this.created_at = new Date(System.currentTimeMillis());
        this.updated_at = new Date(System.currentTimeMillis());
    }

    
    // public Todo(@NotNull @Max(50) UUID id, @NotEmpty @Min(10) @Max(50) String name, @Max(255) String description,
    //         String priority_level, String status) {
    //             if (id == null){
    //                 this.id = UUID.randomUUID();
    //             } else {
    //                 this.id = id;
    //             }
    //     this.name = name;
    //     this.description = description;
    //     this.priority_level = priority_level;
    //     this.status = status;
    // }


    public Todo(UUID id, String name, String description, Date due_date, String priority_level, String status,
            Date created_at, Date updated_at) {
        if (id == null){
            this.id = UUID.randomUUID();
        } else {
            this.id = id;
        }
        this.name = name;
        this.description = description;
        this.due_date = due_date;
        this.priority_level = priority_level;
        this.status = status;
        this.created_at = created_at;
        this.updated_at = updated_at;
    }


    // get setters

    public UUID getId() {
        return id;
    }
    public void setId(UUID id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public Date getDue_date() {
        return due_date;
    }
    public void setDue_date(Date due_date) {
        this.due_date = due_date;
    }
    public String getPriority_level() {
        return priority_level;
    }
    public void setPriority_level(String priority_level) {
        this.priority_level = priority_level;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    public Date getCreated_at() {
        return created_at;
    }
    public void setCreated_at(Date created_at) {
        this.created_at = created_at;
    }
    public Date getUpdated_at() {
        return updated_at;
    }
    public void setUpdated_at(Date updated_at) {
        this.updated_at = updated_at;
    }

//     public Map<String, String> toMap(){
//     Map<String, String> todoMap = new HashMap<>();
//     todoMap.put("id", id.toString());
//     todoMap.put("name", name);
//     todoMap.put("description", description);
//     todoMap.put("due_date", due_date.toString());
//     todoMap.put("priority_level", priority_level);
//     todoMap.put("status", status);    
//     todoMap.put("created_at",created_at.toString());    
//     todoMap.put("updated_at",updated_at.toString());    
//     return todoMap;
//    }


//    @Override
//    public String toString(){
//     ObjectMapper objectMapper = new ObjectMapper(); 
//     try {
//         return objectMapper.writeValueAsString(this); // turn object into string
//     } catch (JsonProcessingException e) {
//         e.printStackTrace();
//         return null;
//     }
//    }

    @Override
    public String toString(){
        JsonObjectBuilder builder = Json.createObjectBuilder();
        builder.add("id", id.toString());
        builder.add("name", name);
        builder.add("description", description);
        builder.add("due_date", Long.toString(due_date.getTime()));
        builder.add("priority_level", priority_level);
        builder.add("status", status);   
        builder.add("created_at",Long.toString(created_at.getTime()));  
        builder.add("updated_at",Long.toString(updated_at.getTime()));
        JsonObject jsonObject = builder.build();
        return jsonObject.toString();
    }
    
    public Todo parseTodo(JsonObject jsonObject){
        Todo todo = new Todo();
        todo.setId(UUID.fromString(jsonObject.getString("id").replaceAll("\"", "")));
        todo.setName(jsonObject.getString("name").replaceAll("\"", ""));
        
        todo.setDescription(jsonObject.getString("description").replaceAll("\"", ""));
        String dDate = jsonObject.getString("due_date").replaceAll("\"", "");
        Date ddate = new Date(Long.parseLong(dDate));
        todo.setDue_date(ddate);
        todo.setPriority_level(jsonObject.getString("priority_level").replaceAll("\"", ""));
        todo.setStatus(jsonObject.getString("status").replaceAll("\"", ""));
        String cDate = jsonObject.getString("created_at").replaceAll("\"", "");
        Date cdate = new Date(Long.parseLong(cDate));
        todo.setCreated_at(cdate);
        String uDate = jsonObject.getString("updated_at").replaceAll("\"", "");
        Date udate = new Date(Long.parseLong(uDate));
        todo.setUpdated_at(udate);
        return todo;
    }
    
}
