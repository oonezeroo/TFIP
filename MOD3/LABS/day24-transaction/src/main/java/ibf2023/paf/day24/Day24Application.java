package ibf2023.paf.day24;


import java.util.Date;
import java.util.LinkedList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import ibf2023.paf.day24.model.Customer;
import ibf2023.paf.day24.model.Order;
import ibf2023.paf.day24.model.OrderDetails;
import ibf2023.paf.day24.service.OrderService;

@SpringBootApplication
public class Day24Application implements CommandLineRunner{

	@Autowired
	private OrderService service;

	public static void main(String[] args) {
		SpringApplication.run(Day24Application.class, args);
	}

	@Override
	public void run(String... args) throws Exception {

		Customer customer = new Customer();
		customer.setName("fred");
		customer.setEmail("fred@email.com");

		Order order = new Order();
		order.setDeliveryDate(new Date());
		order.setComments("testing 123");
		order.setRush(true);

		List<OrderDetails> detailList = new LinkedList<>();
	
		OrderDetails od = new OrderDetails();
		od.setItems("apple");
		od.setQuantity(2);
		detailList.add(od);

		od = new OrderDetails();
		od.setItems("orange");
		od.setQuantity(5);
		detailList.add(od);

		service.saveOrder(customer, order, detailList);
		

	}

}
