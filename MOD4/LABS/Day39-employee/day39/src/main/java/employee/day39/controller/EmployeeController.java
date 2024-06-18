package employee.day39.controller;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.multipart.MultipartFile;

import employee.day39.exception.ResponseMessage;
import employee.day39.model.Employee;
import employee.day39.svc.EmployeeService;




@Controller
@RequestMapping("/api")
@CrossOrigin
public class EmployeeController {

    @Autowired
    private EmployeeService service;

      @PostMapping(path="/submit")
     public ResponseEntity<ResponseMessage> uploadFileToDirectory(@RequestPart String firstname,@RequestPart String lastname, @RequestPart String email, @RequestPart MultipartFile file) throws IOException{
         
        try {
        
            service.saveEmployee(firstname, lastname, email, file);
             String message = "File uploaded successfully";
             
             return ResponseEntity.ok().body(new ResponseMessage(message));

         } catch (Exception e) {
             String messsage = e.toString();
             e.printStackTrace();
             return ResponseEntity.status(HttpStatus.EXPECTATION_FAILED).body(new ResponseMessage(messsage));
         }  

     }

     @GetMapping(path="/employeelist")
     public ResponseEntity<List<Employee>> getAllEmployee(){
        List<Employee> employees = service.getAllEmployee();
        return ResponseEntity.ok().body(employees);
     }

     
    @GetMapping(path="/employee/{id}")
    public ResponseEntity<List<Employee>> getEmployeeById(@PathVariable String id) {
        return ResponseEntity.ok().body(service.getEmployeeById(id));
    }

    @DeleteMapping(path="/employee/delete/{id}")
    public ResponseEntity<ResponseMessage> deleteById(@PathVariable String id) {
        
        try {
            service.deleteByEmployeeById(id);
            String message = "Employee deleted successfully";
            return ResponseEntity.status(HttpStatus.OK).body(new ResponseMessage(message));

        } catch (Exception e) {
            String messsage = e.toString();
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.EXPECTATION_FAILED).body(new ResponseMessage(messsage));
        }
    }

    @PutMapping(path="/employee/update/{id}/submit")
    public ResponseEntity<ResponseMessage> updateById(@PathVariable String id, @RequestPart String firstname, @RequestPart String lastname, @RequestPart String email) {
        try {
            service.updateByEmployeeById(id, firstname, lastname, email);
            String message = "Employee updated successfully";
            return ResponseEntity.status(HttpStatus.OK).body(new ResponseMessage(message));

        } catch (Exception e) {
            String messsage = e.toString();
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.EXPECTATION_FAILED).body(new ResponseMessage(messsage));
        }
    }
    

    
}
