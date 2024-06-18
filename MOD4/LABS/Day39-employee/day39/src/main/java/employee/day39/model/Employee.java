package employee.day39.model;

import org.springframework.jdbc.support.rowset.SqlRowSet;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class Employee {
    String id;
    String firstname;
    String lastname;
    String email;
    String profilepic;


    
    public Employee rsToObject(SqlRowSet rs) {
            String id = rs.getString("id");
            String firstname = rs.getString("firstname");
            String lastname = rs.getString("lastname");
            String email = rs.getString("email");
            String profilepic = rs.getString("profilepic");
            return new Employee(id, firstname, lastname, email, profilepic);
    }  

    
}
