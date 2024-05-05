package ibf2023.paf.day24.model;

import java.util.UUID;

public class Customer {
    private String customer_id;
    private String name;
    private String email;
    
    public Customer() {
        if (customer_id == null) {
            this.customer_id = UUID.randomUUID().toString().substring(0, 8);
        }
    }
    public Customer(String customer_id, String name, String email) {
        if (customer_id == null) {
            this.customer_id = UUID.randomUUID().toString().substring(0, 8);
        }
        
        this.name = name;
        this.email = email;
    }
    public String getCustomer_id() {
        return customer_id;
    }
    public void setCustomer_id(String customer_id) {
        this.customer_id = customer_id;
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


    
}
