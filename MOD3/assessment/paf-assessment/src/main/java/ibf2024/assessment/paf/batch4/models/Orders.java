package ibf2024.assessment.paf.batch4.models;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class Orders {

    private Integer beerId;

    @Min(value = 1, message = "must be greater than zero")
    private Integer quantity;


    public Orders() {
    }
    
    public Orders(Integer beerId, Integer quantity) {
        this.beerId = beerId;
        this.quantity = quantity;
    }
    public Integer getBeerId() {
        return beerId;
    }
    public void setBeerId(Integer beerId) {
        this.beerId = beerId;
    }
    public Integer getQuantity() {
        return quantity;
    }
    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "Orders [beerId=" + beerId + ", quantity=" + quantity + "]";
    }

    
}
