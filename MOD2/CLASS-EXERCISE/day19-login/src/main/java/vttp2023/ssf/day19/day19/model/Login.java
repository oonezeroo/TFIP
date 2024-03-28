package vttp2023.ssf.day19.day19.model;

public class Login {
    
    private String name;

    private String password;

    private Attempt attempt;

  

    public Login() {
    }

 


    public Login(String name, String password, Attempt attempt) {
        this.name = name;
        this.password = password;
        this.attempt = attempt;
    }




    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }




    public Attempt getAttempt() {
        return attempt;
    }




    public void setAttempt(Attempt attempt) {
        this.attempt = attempt;
    }

    

    
}
