package ibf2023.paf.day24.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ibf2023.paf.day24.model.Customer;
import ibf2023.paf.day24.model.Order;
import ibf2023.paf.day24.model.OrderDetails;
import ibf2023.paf.day24.repo.CustomerRepository;
import ibf2023.paf.day24.repo.OrderDetailsRepository;
import ibf2023.paf.day24.repo.OrderRepository;

@Service
public class OrderService {
    

    @Autowired
    private OrderRepository oRepo;

    @Autowired
    private OrderDetailsRepository odRepo;

    @Autowired
    private CustomerRepository cRepo;

    @Transactional(rollbackFor = OrderException.class)
    public void saveOrder(Customer customer, Order order, List<OrderDetails> orderDetails) throws OrderException {
        try {
            cRepo.saveCustomer(customer);
            oRepo.saveOrder(order, customer);
            odRepo.saveOrderDetails(orderDetails, order);
        } catch (OrderException e) {
            System.out.println(e.getMessage());
        }
    }

}
