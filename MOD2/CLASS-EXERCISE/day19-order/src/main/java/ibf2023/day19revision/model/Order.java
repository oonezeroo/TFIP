package ibf2023.day19revision.model;

import java.security.SecureRandom;
import java.util.List;
import java.util.Random;

public class Order {

    // {"name":"fred","email":"fred@gmail.com","rush":true,"comments":"give a big plastic bag","items":[{"item":"apple","quantity":4}]}

    private Integer id;

    private String name;

    private String email;

    private boolean rush;

    private String comments;

    private List<Item> items;


    



    public Order() {
        Random rand = new SecureRandom();
        this.id = rand.nextInt(2147483647);
    }








    public Integer getId() {
        return id;
    }






    public void setId(Integer id) {
        this.id = id;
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






    public boolean isRush() {
        return rush;
    }






    public void setRush(boolean rush) {
        this.rush = rush;
    }






    public String getComments() {
        return comments;
    }






    public void setComments(String comments) {
        this.comments = comments;
    }






    public List<Item> getItems() {
        return items;
    }






    public void setItems(List<Item> items) {
        this.items = items;
    }



    @Override
    public String toString() {
        return "Order [id=" + id + ", name=" + name + ", email=" + email + ", rush=" + rush + ", comments=" + comments
                + ", items=" + items + "]";
    }


    


    
   
}