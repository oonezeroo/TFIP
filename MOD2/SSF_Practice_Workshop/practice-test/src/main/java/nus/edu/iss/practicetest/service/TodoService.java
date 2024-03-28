package nus.edu.iss.practicetest.service;

import java.io.StringReader;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.json.Json;
import jakarta.json.JsonObject;
import jakarta.json.JsonReader;
import nus.edu.iss.practicetest.model.Todo;
import nus.edu.iss.practicetest.repo.TodoRepo;

@Service
public class TodoService {

    @Autowired
    TodoRepo todoRepo;

    public List<Todo> getEntireList() {

        Map<String, String> rawData = todoRepo.getEntireList();
        List<Todo> listOfJson = new ArrayList<>();
        for (Map.Entry<String, String> entry : rawData.entrySet()) {
            String jsonString = entry.getValue();
            JsonReader reader = Json.createReader(new StringReader(jsonString));
            JsonObject jsonObject = reader.readObject();
            Todo todo = new Todo();
            listOfJson.add(todo.parseTodo(jsonObject));
        }

        return listOfJson;
    }

    public List<Todo> getListByStatus(String status) {
        List<Todo> listByStatus = new LinkedList<>();
        List<Todo> entireList = getEntireList();

        for (Todo todo : entireList) {
            if (todo.getStatus().equals(status)) {
                listByStatus.add(todo);
            }
        }
        if (listByStatus.isEmpty()) {
            return entireList;
        }
        return listByStatus;
    }

    public void addTodo(UUID id, Todo todo) {
        todoRepo.saveTodo(id.toString(), todo.toString());
    }

    public void deleteTodo(String id){
        todoRepo.deleteTodo(id);
    }

    public Todo getOneTodo(String id){
        String oneTodo = todoRepo.getOneTodo(id);
        JsonReader reader = Json.createReader(new StringReader(oneTodo));
        JsonObject todo = reader.readObject();
        return new Todo().parseTodo(todo);

    }

    public void editTodo(String id, Todo todo){
        todoRepo.updateTodo(id, todo.toString());
    }

}
