package com.example.day13.models;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class Item {
    // <input type="text" name="name">
    @NotEmpty(message="Please enter name")
    @Size(min=2, max=64, message="You name must be between 2 to 64 characters")
    private String name;
    // <input type="number" name="quantity">

    @Min(value=1, message="You must order at leat 1 item")
    @NotNull(message="you must order at least 1 item")
    private Integer quantity;


    public String getName() {
        return this.name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public Integer getQuantity() {
        return quantity;
    }
    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
    @Override
    public String toString() {
        return "Items [name=" + name + ", quantity=" + quantity + "]";
    }

    
}
