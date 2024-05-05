package ibf2023.paf.day24.model;

public class OrderDetails {
    
    private String items;
    private Integer quantity;

    public OrderDetails(String items, Integer quantity) {
        this.items = items;
        this.quantity = quantity;
    }
    public OrderDetails() {
    }
    public String getItems() {
        return items;
    }
    public void setItems(String items) {
        this.items = items;
    }
    public Integer getQuantity() {
        return quantity;
    }
    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    
    
}
