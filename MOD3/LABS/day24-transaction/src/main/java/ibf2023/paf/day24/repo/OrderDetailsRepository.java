package ibf2023.paf.day24.repo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;


import ibf2023.paf.day24.model.Order;
import ibf2023.paf.day24.model.OrderDetails;

@Repository
public class OrderDetailsRepository implements Queries{
    @Autowired
    private JdbcTemplate template;

    public void saveOrderDetails(List<OrderDetails> orderDetails, Order order){
        for (OrderDetails orderDetail : orderDetails) {
            template.update(SAVE_ORDER_DETAILS, orderDetail.getItems(), orderDetail.getQuantity(), order.getOrder_id());

        }
    }
}
