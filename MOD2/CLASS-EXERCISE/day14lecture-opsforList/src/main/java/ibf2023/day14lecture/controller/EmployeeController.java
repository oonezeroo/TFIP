package ibf2023.day14lecture.controller;

import java.io.FileNotFoundException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;


import ibf2023.day14lecture.model.Employee;
import ibf2023.day14lecture.repo.EmployeeRepo;
import ibf2023.day14lecture.restcontroller.EmployeeRestController;
import jakarta.validation.Valid;


@Controller // there's forward controller 
@RequestMapping(path="/employees") // method=Requestmethod.GET
public class EmployeeController {
    
    // @Autowired // dependencies injection, suppose to be in service. This does auto instatiation: empRepo = new EmployeeRepo(); so we can use across 
    // EmployeeRepo employeeRepo; // refer to the repo class

    @Autowired
    EmployeeRestController employeeRestController;

    // http:localhost:8080/employees/add
    @GetMapping(path="/add", produces="text/html")
    public String employeeAdd(Model model){
        
        Employee employee = new Employee();
        model.addAttribute("employeeNew", employee); //employeeNew 

        // have an employee.html in resources/templates folder
        return "employeeadd"; 
    }



    @PostMapping(path="/add")
    public String saveEmployee(@Valid @ModelAttribute("employeeNew") Employee employeeForm, BindingResult result, Model model) throws FileNotFoundException{
        if (result.hasErrors()) {

            return "employeeadd";
        }
        // perform some operations
        // e.g. save to a file or db
        // redirect to a success page
        // employeeRepo.save(employeeForm);
        employeeRestController.createEmployee(employeeForm);

        model.addAttribute("savedEmployee", employeeForm);
        return "success";
     }


     // show listing
     @GetMapping(path="/list")
     public String EmployeeList(Model model) throws ParseException{
        // List<Employee> employees = employeeRepo.findAllEmployees();
        List<Employee> employees = new ArrayList<>();
        List<Employee> retreivedData = employeeRestController.getEmployeeList().getBody();
        employees.addAll(retreivedData);
        model.addAttribute("employees", employees);
        return "employeelist";
     }

     @GetMapping(path="{email}")
     public String oneEmployee(@PathVariable String email, Model model) throws ParseException{
        Employee employee = employeeRestController.getOneEmployee(email).getBody();
        System.out.println("getbody:" + employee.toString());
        model.addAttribute("oneemployee", employee);
        return "oneemployee";
     }


    

     // delete employee
     @GetMapping(path="/delete/{email}")
     public String deleteEmployee(@PathVariable("email") String email) throws FileNotFoundException, ParseException{
        // Employee employee = employeeRepo.findbyEmail(email);
        // Boolean isDeleted = employeeRepo.deleteEmployee(employee);
        employeeRestController.deleteOneEmployee(email);
        return "redirect:/employees/list"; // bring back to the EmployeeList() to retrieve data and update the list
     }


     @GetMapping(path="/edit/{email}")
     public String employeeEdit(@PathVariable String email, @Valid @ModelAttribute("editemployee") Employee updateForm, BindingResult result, Model model) throws ParseException{
         
        Employee employee = employeeRestController.getOneEmployee(email).getBody();
       System.out.println("oneemployee: " + employee);
        model.addAttribute("editemployee", employee);

       
         return "editemployee"; 
     }

     @PutMapping(path="/edit/{email}/submitted")
     public String editEmployee(@PathVariable String email, @Valid @ModelAttribute("editemployee") Employee updateForm, BindingResult result, Model model) throws ParseException{
        employeeRestController.editOneEmployee(email, updateForm);
        return "redirect:/employees/list";
     }

}
