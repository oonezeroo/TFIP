package ibf2023.day14lecture.repo;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Repository;

import ibf2023.day14lecture.model.Employee;


@Repository 
public class EmployeeRepo {
    
    // save to /Users/jupitoria/Desktop/TFIP/CLASS-EXERCISE/mod2/day14lecture/data
    final String dirPath = "/Users/jupitoria/Desktop/TFIP/CLASS-EXERCISE/mod2/day14lecture/data";

    final String fileName = "employee.txt";

    private List<Employee> employees = new ArrayList<>();

    // public EmployeeRepo() throws ParseException{
    //     // if (employees == null){
    //         employees = new ArrayList<>();

    //     // }
    //     // DateFormat df = new SimpleDateFormat("yyyy-MM-dd");
    //     // Date birthDt = df.parse("1999-09-09");
    //     // Employee emp = new Employee("Walter", "Loo", birthDt, 22000, "walter@gmail.com", "98763468", 127973);
    //     // employees.add(emp);

    //     // birthDt = df.parse("1999-08-01");
    //     // emp = new Employee("Carren", "Koo", birthDt, 29000, "careen@gmail.com", "90003468", 199873);
    //     // employees.add(emp);
    // }


    public List<Employee> findAllEmployees(){
        return employees;
    }


    public Boolean save(Employee employee) throws FileNotFoundException{
        
        Boolean isSaved = false;

        employees.add(employee); // add the new employee record to the List<Employee> object
        System.out.println(employees);

        // open a file stream to write the new employee record to a file
        File file = new File(dirPath + "/" + fileName);
        OutputStream os = new FileOutputStream(file, false); // if set true, it will keep adding on to the file
        PrintWriter pw = new PrintWriter(os);
        for (Employee eachEmployee : employees) {
            pw.println(eachEmployee.toString());
        }
        // pw.println(employees.toString());
        pw.flush();
        pw.close();


        return isSaved;
    }

    public Employee findbyEmail(String email){ 
        Employee retrievedEmployee = employees.stream().filter(e -> e.getEmail().equals(email)).findFirst().get(); // filter find equals email find first, get is to pass back a value
        return retrievedEmployee;
    }

    public Boolean deleteEmployee(Employee employee) throws FileNotFoundException{

        // true means deleted successfully

        Boolean isDeleted = false;
        
        int indevalue = employees.indexOf(employee); // return a integer 5, use it to delete the record

        // record found in arr start from index 0
        // -1 means not found
        if (indevalue >= 0) {
            employees.remove(indevalue);
            isDeleted = true;

            File file = new File(dirPath + "/" + fileName);
            OutputStream os = new FileOutputStream(file, false); // if set true, it will keep adding on to the file
            PrintWriter pw = new PrintWriter(os);
            for (Employee eachEmployee : employees) {
                pw.println(eachEmployee.toString());
            }
            pw.flush();
            pw.close();
    
        }

        return isDeleted;
    }

}
