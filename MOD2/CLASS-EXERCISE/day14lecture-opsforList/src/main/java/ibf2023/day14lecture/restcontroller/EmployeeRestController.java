package ibf2023.day14lecture.restcontroller;

import java.text.ParseException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import ibf2023.day14lecture.model.Employee;
import ibf2023.day14lecture.service.EmployeeService;

@RestController
@RequestMapping("/api/employees")
public class EmployeeRestController {

    @Autowired
    EmployeeService employeeService;

    @PostMapping("/add")
    public ResponseEntity<String> createEmployee(Employee payload){
        employeeService.addNewEmployee(payload);
        return ResponseEntity.ok("new employee added");

    }

    @GetMapping("/list")
    public ResponseEntity<List<Employee>> getEmployeeList() throws ParseException{
        return ResponseEntity.ok().body(employeeService.getAllEmployees());
    }

    @GetMapping("/{email}")
    public ResponseEntity<Employee> getOneEmployee(@PathVariable("email" ) String email) throws ParseException{
        return ResponseEntity.ok().body(employeeService.getOneEmployee(email));
    }

    @PutMapping("/edit/{email}/submitted")
    public ResponseEntity<Boolean> editOneEmployee(@PathVariable("email" ) String email, Employee updatedInfo) throws ParseException{
        employeeService.editOneEmployee(email, updatedInfo);
        return ResponseEntity.ok(true);
    }

    @DeleteMapping("/delete/{email}")
    public ResponseEntity<Boolean> deleteOneEmployee(@PathVariable("email" ) String email) throws ParseException{
        employeeService.deleteOneEmployee(email);
        return ResponseEntity.ok(true);
    }
}
