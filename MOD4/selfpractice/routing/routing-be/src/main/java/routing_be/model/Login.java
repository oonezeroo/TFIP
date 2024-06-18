package routing_be.model;

import java.util.Date;

public class Login {
    

    String name;
    String email;
    Integer phone;
    Date dob;
    public Login() {
    }
    public Login(String name, String email, Integer phone, Date dob) {
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.dob = dob;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public Integer getPhone() {
        return phone;
    }
    public void setPhone(Integer phone) {
        this.phone = phone;
    }
    public Date getDob() {
        return dob;
    }
    public void setDob(Date dob) {
        this.dob = dob;
    }


    
}
