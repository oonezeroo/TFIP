package sg.edu.nus.iss;

public class Mailmerge {
    private String firstName;
    private String address;
    private String years;
    
    public Mailmerge(String firstName, String address, String years) {
        this.firstName = firstName;
        this.address = address;
        this.years = years;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getYears() {
        return years;
    }

    public void setYears(String years) {
        this.years = years;
    }


    

}
