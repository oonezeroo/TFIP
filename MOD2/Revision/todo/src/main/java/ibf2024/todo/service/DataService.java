package ibf2024.todo.service;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.StringReader;
import java.text.ParseException;
import java.text.SimpleDateFormat;

import java.util.Date;
import java.util.LinkedList;
import java.util.List;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import ibf2024.todo.model.Todo;
import ibf2024.todo.repo.DataRepo;
import jakarta.json.Json;
import jakarta.json.JsonArray;
import jakarta.json.JsonObject;
import jakarta.json.JsonReader;
import jakarta.json.JsonValue;

@Service
public class DataService {

    @Autowired
    DataRepo dataRepo;

    public List<Todo> readDataFromFile() throws ParseException, IOException {
        Resource resource = new ClassPathResource("todos.txt");
        InputStream inputStream = resource.getInputStream();
        BufferedReader br = new BufferedReader(new InputStreamReader(inputStream));
        StringBuilder strbuilder = new StringBuilder();
        String line = "";
        while ((line = br.readLine()) != null) {
            strbuilder.append(line);
        }
        br.close();

        String dataString = strbuilder.toString();

        JsonReader reader = Json
                .createReader(new StringReader(dataString.replaceAll("[“”]", "\"").replace((char) 160, ' ')));
        List<Todo> todoList = new LinkedList<>();
        JsonArray jsonArray = reader.readArray();
        for (JsonValue jsonValue : jsonArray) {
            todoList.add(cleanUpRawData(jsonValue.asJsonObject()));
        }
        return todoList;

    }

    public Todo cleanUpRawData(JsonObject jsonObject) throws ParseException {
        Todo todo = new Todo();
        UUID id = UUID.fromString(jsonObject.getString("id"));
        todo.setId(id);
        todo.setName(jsonObject.getString("name"));
        todo.setDescription(jsonObject.getString("description"));
        SimpleDateFormat formatter = new SimpleDateFormat("EEE, MM/dd/yyyy");
        Date due_date = formatter.parse(jsonObject.getString("due_date"));
        todo.setDue_date(due_date);
        todo.setPriority_level(jsonObject.getString("priority_level"));
        todo.setStatus(jsonObject.getString("status"));
        Date created_at = formatter.parse(jsonObject.getString("created_at"));
        todo.setCreated_at(created_at);
        Date updated_at = formatter.parse(jsonObject.getString("updated_at"));
        todo.setUpdated_at(updated_at);
        return todo;
    }

    public void createTodo(Todo todo) {
        dataRepo.createTodo(todo);
    }

    public List<Todo> getAll() throws ParseException {
        List<Todo> listOfTodo = new LinkedList<>();
        List<String> listOfJson = dataRepo.getAll();
        for (String json : listOfJson) {
            JsonReader reader = Json.createReader(new StringReader(json));
            JsonObject jsonObject = reader.readObject();
            listOfTodo.add(parseToObject(jsonObject));
        }
        return listOfTodo;
    }


    public Todo getById(String id) throws ParseException{
        JsonReader reader = Json.createReader(new StringReader(dataRepo.getById(id)));
        JsonObject jsonObject = reader.readObject();
        Todo todo = parseToObject(jsonObject);
        return todo;
    }

    public List<Todo> getByStatus(String status) throws ParseException {
        List<Todo> all = getAll();

        List<Todo> listByStatus = new LinkedList<>();

        for (Todo todo : all) {
            if (todo.getStatus().equals(status)) {
                listByStatus.add(todo);
            }
        }

        if (listByStatus.isEmpty()) {
            return all;
        } else

            return listByStatus;
    }


  

    public void deleteById(String id) throws ParseException{
        JsonReader reader = Json.createReader(new StringReader(dataRepo.getById(id)));
        JsonObject jsonObject = reader.readObject();
        Todo todo = parseToObject(jsonObject);
        dataRepo.deleteById(id, todo);
    }



    public void updateById(String id, Todo todo) throws ParseException{
        dataRepo.updateById(id, todo);
    }





    public Todo parseToObject(JsonObject jsonObject) throws ParseException {
        Todo todo = new Todo();
        UUID id = UUID.fromString(jsonObject.getString("id"));
        todo.setId(id);
        todo.setName(jsonObject.getString("name"));
        todo.setDescription(jsonObject.getString("description"));
        Long long_due_date = jsonObject.getJsonNumber("due_date").longValue();
        Date due_date = new Date(long_due_date);
        todo.setDue_date(due_date);
        todo.setPriority_level(jsonObject.getString("priority_level"));
        todo.setStatus(jsonObject.getString("status"));
        Long long_created_at = jsonObject.getJsonNumber("created_at").longValue();
        Date created_at = new Date(long_created_at);
        todo.setCreated_at(created_at);
        Long long_updated_at = jsonObject.getJsonNumber("updated_at").longValue();
        Date updated_at = new Date(long_updated_at);
        todo.setUpdated_at(updated_at);
        return todo;
    }

}
