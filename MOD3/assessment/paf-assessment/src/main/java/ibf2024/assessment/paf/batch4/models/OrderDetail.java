package ibf2024.assessment.paf.batch4.models;

import java.util.Date;
import java.util.List;
import java.util.UUID;

import org.springframework.data.annotation.Id;

public class OrderDetail {
    @Id
    private UUID orderId;
    private Date date = new Date();
    private Integer breweryId;
    private List<Orders> orders;
    public OrderDetail() {
        if (orderId == null) {
            this.orderId = UUID.randomUUID();
        }
        
    }
    public OrderDetail(Integer orderId, Date date, Integer breweryId, List<Orders> orders) {
        if (orderId == null) {
            this.orderId = UUID.randomUUID();
        }
        this.date = date;
        this.breweryId = breweryId;
        this.orders = orders;
    }
    public UUID getOrderId() {
        return orderId;
    }
    public void setOrderId(UUID orderId) {
        this.orderId = orderId;
    }
    public Date getDate() {
        return date;
    }
    public void setDate(Date date) {
        this.date = date;
    }
    public Integer getBreweryId() {
        return breweryId;
    }
    public void setBreweryId(Integer breweryId) {
        this.breweryId = breweryId;
    }
    public List<Orders> getOrders() {
        return orders;
    }
    public void setOrders(List<Orders> orders) {
        this.orders = orders;
    }
    @Override
    public String toString() {
        return "OrderDetail [orderId=" + orderId + ", date=" + date + ", breweryId=" + breweryId + ", orders=" + orders
                + "]";
    }
  

    
}
