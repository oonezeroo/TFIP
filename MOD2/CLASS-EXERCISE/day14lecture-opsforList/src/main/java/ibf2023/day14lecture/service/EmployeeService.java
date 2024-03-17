package ibf2023.day14lecture.service;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ibf2023.day14lecture.model.Employee;
import ibf2023.day14lecture.repo.EmployeeRepo;

@Service
public class EmployeeService {
    
    @Autowired
    EmployeeRepo employeeRepo;

    // add new employee
    public void addNewEmployee(Employee employee){
        employeeRepo.addToList(employee.toString());
    }

    // get all employee list
    public List<Employee> getAllEmployees() throws ParseException{
        List<String> rawData = employeeRepo.getAllFromList();
        List<Employee> listOfEmployees = new ArrayList<>();
        for (String employee : rawData) {
            listOfEmployees.add(creatEmployeeFromRawData(employee));
        }
        return listOfEmployees;
    }

    public Employee getOneEmployee(String email) throws ParseException{
        List<String> rawData = employeeRepo.getAllFromList();
        String matchingRecord = rawData.stream().filter(s -> s.contains(email)).findFirst().orElse("");
        System.out.println("matching record; " + matchingRecord);
        return creatEmployeeFromRawData(matchingRecord);
    }
    
    public void deleteOneEmployee(String email){
        List<String> rawData = employeeRepo.getAllFromList();
        String matchingRecord = rawData.stream().filter(s -> s.contains(email)).findFirst().orElse("");
        employeeRepo.deleteByEmail(matchingRecord);
    }

    public void editOneEmployee(String email, Employee employee){
        List<String> rawData = employeeRepo.getAllFromList();
        String matchingRecord = rawData.stream().filter(s -> s.contains(email)).findFirst().orElse("");
        String newValue = employee.toString();
        employeeRepo.updateByEmail(matchingRecord, newValue);
    }


    private Employee creatEmployeeFromRawData(String oneRawData) throws ParseException{
        String[] employeeDetail = oneRawData.split(",");
        Employee oneEmployee = new Employee();
        oneEmployee.setFirstName(employeeDetail[0]);
        oneEmployee.setLastName(employeeDetail[1]);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date birthday = sdf.parse(employeeDetail[2]);
        oneEmployee.setBirthday(birthday);
        oneEmployee.setSalary(Integer.parseInt(employeeDetail[3]));
        oneEmployee.setEmail(employeeDetail[4]);
        oneEmployee.setPhoneNo(employeeDetail[5]);
        oneEmployee.setPostalCode(Integer.parseInt(employeeDetail[6]));
        return oneEmployee;
    }
 
}
