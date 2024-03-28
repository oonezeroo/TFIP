package main.java.vttp2023.ssf.day19.day19.Service;

import org.springframework.stereotype.Service;

import vttp2023.ssf.day19.day19.model.Login;

@Service
public class LoginService {
    
    public boolean loginMatch(Login login){
        
        String name = login.getName();
        String password = login.getPassword();
        if (name == "fred" && password == "123") {
            return true;
        } else
        return false;
    }

   
}
