package sg.edu.nus.iss.ibfb4ssfassessment.model;

import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;


public class Login {

    @NotEmpty(message = "cannot be empty")
    @NotNull(message = "cannot be empty")
    @Email(message = "must be valid email in <emailname>@<domain_name> format")
    @Size(max = 50, message = "maximum 50 characters")
    private String email;

    @Past(message = "Birth date must be in the past")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @NotNull(message = "Date cannot be empty")
    private Date birthDate;

    public Login(
            @NotEmpty(message = "cannot be empty") @Email(message = "must be valid email") @Size(max = 50, message = "maximum 50 characters") String email,
            @Past(message = "Birth date must be in the past") Date birthDate) {
        this.email = email;
        this.birthDate = birthDate;
    }

    public Login() {
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Date getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(Date birthDate) {
        this.birthDate = birthDate;
    }

    

    
    
}
