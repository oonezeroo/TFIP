package ibf2024.todo.model;

import java.util.Date;
import java.util.UUID;

import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.module.SimpleModule;

import ibf2024.todo.util.DateToEpochSerializer;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;



public class Todo {

    
    private UUID id;

    @NotEmpty(message = "Cannot be empty")
    @Size(min = 4, max = 50, message = "Name must be between 10 - 50 characters")
    private String name;

    @Size(max = 255, message = "Maximum length is 255 characters")
    @NotEmpty(message = "cannot be empty")
    private String description;

    @NotNull(message = "choose a date")
    @FutureOrPresent(message = "Must be today or in the future")
    @DateTimeFormat(pattern = "yyyy-MM-dd")

    private Date due_date;

    private String priority_level;

    private String status;

    private Date created_at;

    private Date updated_at;

    public Todo() {
        if (id == null) {
            this.id = UUID.randomUUID();
        }
        this.id = id;
        this.created_at = new Date(System.currentTimeMillis());
        this.updated_at = new Date(System.currentTimeMillis());

    }

    public Todo(UUID id, String name, String description, Date due_date, String priority_level, String status,
            Date created_at, Date updated_at) {
        if (id == null) {
            this.id = UUID.randomUUID();
        }
        this.id = id;
        this.name = name;
        this.description = description;
        this.due_date = due_date;
        this.priority_level = priority_level;
        this.status = status;
        this.created_at = created_at;
        this.updated_at = updated_at;
    }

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

     @Override
    public String toString() {
        ObjectMapper mapper = new ObjectMapper();

        SimpleModule module = new SimpleModule();
        module.addSerializer(Date.class, new DateToEpochSerializer());
        mapper.registerModule(module);

        String jsonString = "";
        try {
            jsonString = mapper.writeValueAsString(this);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        return jsonString;
    }


}
