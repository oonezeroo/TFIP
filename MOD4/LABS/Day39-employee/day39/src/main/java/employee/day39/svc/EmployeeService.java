package employee.day39.svc;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import employee.day39.model.Employee;
import employee.day39.repo.EmployeeRepo;


@Service
public class EmployeeService {
    

       @Autowired
        EmployeeRepo repo;

    public String saveEmployee(String firstname, String lastname, String email, MultipartFile uploadFile){
        return repo.save(firstname, lastname, email, uploadFile);
    }

    public List<Employee> getAllEmployee(){
        return repo.getAll();
    }

    public List<Employee> getEmployeeById(String id){
        return (repo.getEmployeeById(id));
    }

    public void deleteByEmployeeById(String id){
        repo.deleteById(id);
    }

    public void updateByEmployeeById(String id, String firstname, String lastname, String email){
        repo.updateById(id, firstname, lastname, email);
    }

}
