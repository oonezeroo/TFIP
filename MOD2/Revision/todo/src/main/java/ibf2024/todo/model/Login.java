package ibf2024.todo.model;


public class Login {
    

    private String fullname;
     
    private int age;

    public Login(String fullname, int age) {
        this.fullname = fullname;
        this.age = age;
    }

    public Login() {
    }

    public String getFullname() {
        return fullname;
    }

    public void setFullname(String fullname) {
        this.fullname = fullname;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }


    
}
