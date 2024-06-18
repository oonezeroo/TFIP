package employee.day39.repo;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;
import org.springframework.stereotype.Repository;
import org.springframework.web.multipart.MultipartFile;

import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.model.CannedAccessControlList;
import com.amazonaws.services.s3.model.ObjectMetadata;
import com.amazonaws.services.s3.model.PutObjectRequest;
import com.amazonaws.services.s3.model.PutObjectResult;

import employee.day39.model.Employee;

@Repository
public class EmployeeRepo {

    
    

    @Autowired
    private AmazonS3 s3;

    @Autowired 
    private JdbcTemplate jdbcTemplate;

    private static final String SQL_SAVE_EMPLOYEE_DATA = """
            insert into employee (id, firstname, lastname, email, profilepic) value (?,?,?,?,?)
            """;
    private static final String SQL_GET_ALL_EMPLOYEE = """
            select * from employee
            """;

    private static final String SQL_GET_EMPLOYEE_BY_ID = """
            select * from employee where id = ?
            """;

    private static final String SQL_DELETE_BY_ID = """
            delete from employee where id = ?
            """;

    private static final String SQL_UPDATE_BY_ID = """
            update employee
            set firstname = ?, lastname = ?, email = ?
            where id = ?
            """;


    public String save(String firstname, String lastname, String email, MultipartFile uploadFile){

        String id = UUID.randomUUID().toString().substring(0, 8);

        try {
        Map<String, String> userData = new HashMap<>();

        userData.put("name", firstname.toString());
        userData.put("fileName", uploadFile.getOriginalFilename());

        ObjectMetadata metadata = new ObjectMetadata();
        metadata.setContentType(uploadFile.getContentType());
        metadata.setContentLength(uploadFile.getSize());
        metadata.setUserMetadata(userData);

      
        PutObjectRequest putRequest = new PutObjectRequest("day38", "%s".formatted(id), uploadFile.getInputStream(), metadata);
            
        putRequest.withCannedAcl(CannedAccessControlList.PublicRead);

        PutObjectResult result = s3.putObject(putRequest);

        // System.out.println(">>>> PutObjResult: " + result.getMetadata().toString());
        } catch (Exception e) {
           e.printStackTrace();
        }

        String profilepic = ("https://day38.sgp1.cdn.digitaloceanspaces.com/").concat(id);

        jdbcTemplate.update(SQL_SAVE_EMPLOYEE_DATA, id, firstname, lastname, email, profilepic);


        return id;

    }


    public List<Employee> getAll() {

        List<Employee> results = new LinkedList<>();
        SqlRowSet rs = jdbcTemplate.queryForRowSet(SQL_GET_ALL_EMPLOYEE);
        while (rs.next()) {
            // Employee employee = new Employee();
            // employee.setFirstname(rs.getString("firstname"));
            // employee.setLastname(rs.getString("lastname"));
            // employee.setEmail(rs.getString("email"));
            // employee.setProfilepic(rs.getString("profilepic"));
            results.add(new Employee().rsToObject(rs));
        }
        return results;
    }

    public List<Employee> getEmployeeById(String id){
        SqlRowSet rs = jdbcTemplate.queryForRowSet(SQL_GET_EMPLOYEE_BY_ID, id);
        System.out.println(id + "is is");
        List<Employee> results = new LinkedList<>();
        while (rs.next()) {
            Employee employee = new Employee();
           results.add(employee.rsToObject(rs));
        }
        return results;
    }

    public void deleteById(String id){
        int rowAffected = jdbcTemplate.update(SQL_DELETE_BY_ID, id);
        if (rowAffected > 0) {
            System.out.println("employee deleted!");
        }
        System.out.println("nothing is deleted!");
    }

    public void updateById(String id, String firstname, String lastname, String email){
        jdbcTemplate.update(SQL_UPDATE_BY_ID, firstname, lastname, email, id);
    }

    

            
}
