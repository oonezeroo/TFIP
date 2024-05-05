package ibf2023.paf.day24.repo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import ibf2023.paf.day24.model.Customer;
import ibf2023.paf.day24.model.Order;

@Repository
public class OrderRepository implements Queries{
    
    @Autowired
    private JdbcTemplate template;



    public void saveOrder(Order order, Customer customer){
        template.update(SAVE_ORDER, customer.getCustomer_id(), order.getDeliveryDate(), order.getRush(), order.getComments(), order.getOrder_id());
    }

    
}
