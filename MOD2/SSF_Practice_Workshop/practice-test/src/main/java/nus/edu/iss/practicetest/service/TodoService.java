package nus.edu.iss.practicetest.service;

import java.io.StringReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import jakarta.json.Json;
import jakarta.json.JsonObject;
import jakarta.json.JsonObjectBuilder;
import jakarta.json.JsonReader;
import nus.edu.iss.practicetest.model.Todo;
import nus.edu.iss.practicetest.repo.TodoRepo;

@Service
public class TodoService {


    @Autowired
    TodoRepo todoRepo;

    public List<Todo> getEntireList(){
        
        Map<String, String> rawData = todoRepo.getEntireList();
        List<Todo> listOfJson = new ArrayList<>();
        for (Map.Entry<String, String> entry : rawData.entrySet()) {
            String jsonString = entry.getValue();
            JsonReader reader = Json.createReader(new StringReader(jsonString));
            JsonObject jsonObject = reader.readObject();
            System.out.println("jsonobjjjjjjjj: " + jsonObject.toString());
            Todo todo = new Todo();
            listOfJson.add(todo.parseTodo(jsonObject));
        }
        for (Todo todo : listOfJson) {
            System.out.println("sercvvvvv:  " + todo.getId());
            System.out.println("sercvvvvv:  " + todo.getName());
        }
        
        return listOfJson;
    }



    public void addTodo(UUID id, Todo todo){
        todoRepo.saveTodo(id.toString(), todo.toString());
    }

    
}
