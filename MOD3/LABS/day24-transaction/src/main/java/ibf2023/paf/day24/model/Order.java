package ibf2023.paf.day24.model;


import java.util.Date;
import java.util.UUID;

public class Order {
    private String order_id;
    private Date deliveryDate;
    private Boolean rush;
    private String comments;


    public Order() {
        if (order_id == null) {
            this.order_id = UUID.randomUUID().toString().substring(0, 4);
        }
    }





    public Order(UUID order_id, String name, String email, Date deliveryDate, Boolean rush, String comments) {
        if (order_id == null) {
            this.order_id = UUID.randomUUID().toString().substring(0, 4);
        }
    
        this.deliveryDate = deliveryDate;
        this.rush = rush;
        this.comments = comments;
    }





    public String getOrder_id() {
        return order_id;
    }





    public void setOrder_id(String order_id) {
        this.order_id = order_id;
    }





    









    public Date getDeliveryDate() {
        return deliveryDate;
    }





    public void setDeliveryDate(Date deliveryDate) {
        this.deliveryDate = deliveryDate;
    }





    public Boolean getRush() {
        return rush;
    }





    public void setRush(Boolean rush) {
        this.rush = rush;
    }





    public String getComments() {
        return comments;
    }





    public void setComments(String comments) {
        this.comments = comments;
    }





    

    
    
}
