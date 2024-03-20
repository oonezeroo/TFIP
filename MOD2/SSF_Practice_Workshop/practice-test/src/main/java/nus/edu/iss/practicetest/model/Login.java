package nus.edu.iss.practicetest.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class Login {
    
    @NotBlank
    private String login_name;
    
    @Min(value = 11)
    private int age;


    public Login() {
    }

    
    public String getLogin_name() {
        return login_name;
    }

    public void setLogin_name(String login_name) {
        this.login_name = login_name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

   

    
}
