package sg.edu.nus.iss;

public class Mailmerge {
    // Attr
    private String first_name;
    // private String last_name;
    private String address;
    private String years;

    // constructors
    public Mailmerge(String first_name, String address, String years) {
        this.first_name = first_name;
        this.address = address;
        this.years = years;
    }

    // getters and setters
    public String getFirst_name() {
        return first_name;
    }

    public void setFirst_name(String first_name) {
        this.first_name = first_name;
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
