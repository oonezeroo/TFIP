package ibf2024.todo.restcontroller;

import java.text.ParseException;
import java.util.List;

import org.apache.catalina.connector.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import ibf2024.todo.model.Todo;
import ibf2024.todo.service.DataService;
import jakarta.websocket.server.PathParam;

@RestController
@RequestMapping("/api")
public class TodoRestController {
    @Autowired
    DataService dataService;

    @PostMapping("/added")
    public ResponseEntity<String> createTodo(Todo todo) {
        dataService.createTodo(todo);
        return new ResponseEntity<String>(HttpStatus.OK);
    }

    @GetMapping("/list")
    public ResponseEntity<List<Todo>> getAll() throws ParseException{
        return ResponseEntity.ok().body(dataService.getAll());
    }


    @GetMapping("/list/filter")
    public ResponseEntity<List<Todo>> getByStatus(String status) throws ParseException{
        return ResponseEntity.ok().body(dataService.getByStatus(status));
    }
    
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteById(@PathVariable String id) throws ParseException{
        dataService.deleteById(id);
        return ResponseEntity.ok("Deleted successfully");
    }

    @GetMapping("/edit/{id}")
    public ResponseEntity<Todo> getById(@PathVariable String id) throws ParseException{
        return ResponseEntity.ok().body( dataService.getById(id));
    }

    @PutMapping("/edit/{id}/success")
    public ResponseEntity<String> updateById(@PathVariable String id, Todo todo) throws ParseException{
        dataService.updateById(id, todo);
        return ResponseEntity.ok("Updated successfully");
    }

}
