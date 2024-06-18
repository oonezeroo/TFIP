package self_practice.mongo_crud.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.multipart.MultipartFile;

import self_practice.mongo_crud.model.Emoployee;
import self_practice.mongo_crud.svc.EmployeeService;

@Controller
@RequestMapping(path = "/api")
public class EmployeeController {

    @Autowired
    private EmployeeService service;

    @PostMapping(path = "/submit")
    public ResponseEntity<Boolean> save(@RequestPart String firstname, @RequestPart String lastname,
            @RequestPart String email, MultipartFile file) {
        Boolean saved = service.save(firstname, lastname, email, file);
        // Map<String, String> response = new HashMap<>();
        // response.put("id", id);
        // response.put("message", "Employee saved successfully");

        return ResponseEntity.ok().body(saved);
    }

    @GetMapping("/employeelist")
    public ResponseEntity<List<Emoployee>> findAll() {
        return ResponseEntity.ok().body(service.findAll());
    }

    @GetMapping("/employee/{id}")
    public ResponseEntity<List<Emoployee>> findById(@PathVariable String id) {
        return ResponseEntity.ok().body(service.findById(id));
    }

    @DeleteMapping("/employee/delete/{id}")
    public ResponseEntity<Boolean> deleteById(@PathVariable String id) {
        return ResponseEntity.ok().body(service.deleteById(id));
    }

    @PutMapping("/employee/update/{id}/submit")
    public ResponseEntity<Boolean> updateByID(@RequestPart String id, @RequestPart String firstname, @RequestPart String lastname, @RequestPart String email) {
        return ResponseEntity.ok().body(service.updateByID(id, firstname, lastname, email));
    }

}
