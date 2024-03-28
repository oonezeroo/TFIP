package revision.task1.model;

import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class User {
    @NotEmpty(message = "cannot be empty")
    @Size(min = 5, max = 20, message = "min 5 char, max 20 char")
    private String username;

    @NotEmpty
    @Pattern(regexp = "[mfMF]", message = "please input m/f only")
    private String gender;

    @NotEmpty(message = "cannot be empty")
    @Pattern(regexp = "(8|9)[0-9]{7}", message = "must start from 8 or 9")
    private String telephone;

    public User() {
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    @Override
    public String toString() {
        ObjectMapper mapper = new ObjectMapper();

        return "User [username=" + username + ", gender=" + gender + ", telephone=" + telephone + "]";
    }


    

}
