package ibf2023.day19revision.service;

import java.io.StringReader;
import java.util.List;

import org.springframework.stereotype.Service;

import ibf2023.day19revision.model.Item;
import ibf2023.day19revision.model.Order;
import jakarta.json.Json;
import jakarta.json.JsonObject;
import jakarta.json.JsonReader;

@Service
public class OrderService {

    public Order jsonToObject(String json){
        Order order = new Order();

        // {"name":"fred","email":"fred@gmail.com","rush":true,"comments":"give a big plastic bag","items":[{"item":"apple","quantity":4}]}
        JsonReader reader = Json.createReader(new StringReader(json));
        JsonObject jsonObject = reader.readObject();
        order.setName(jsonObject.getString("name"));
        order.setEmail(jsonObject.getString("email"));
        order.setRush(jsonObject.getBoolean("rush", false));
        order.setComments(jsonObject.getString("comments"));
        
        List<Item> items = jsonObject.getJsonArray("items")
                                     .stream()
                                     .map(value -> value.asJsonObject())
                                     .map(
                                        value -> {
                                            Item item = new Item();
                                            item.setItem(value.getString("item"));
                                            item.setQuantity(value.getInt("quantity"));
                                            return item;
                                            })
                                     .toList();
        
        order.setItems(items);    
        System.out.println(order.toString());                                  
        return order;
    }



    
}
