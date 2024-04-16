package sg.edu.nus.iss.workshop21.restcontroller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import sg.edu.nus.iss.workshop21.model.Customer;
import sg.edu.nus.iss.workshop21.model.Orders;
import sg.edu.nus.iss.workshop21.service.CustomerService;

@RestController
@RequestMapping("/api/v1/customers")
public class CustomerController {
    @Autowired
    private CustomerService customerService;

    @GetMapping
    public List<Customer> getAllCustomers(@RequestParam("limit") int limit, @RequestParam("offset") int offset){
        return customerService.getAllCustomerWithPagination(limit, offset);
    }

    @GetMapping("/{id}")
    public Customer getCustomerById(@PathVariable("id") int id){
        return customerService.getAllCustomerById(id);
    }


@GetMapping("/{id}/orders")
    public List<Orders> getCustomerByOrder(@PathVariable("id") int id){
        return customerService.getCustomerByOrder(id);
    }



}
