package sg.edu.nus.iss.workshop21.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sg.edu.nus.iss.workshop21.exception.CustomerNotFoundException;
import sg.edu.nus.iss.workshop21.exception.InvalidIDException;
import sg.edu.nus.iss.workshop21.model.Customer;
import sg.edu.nus.iss.workshop21.model.Orders;
import sg.edu.nus.iss.workshop21.repo.CustomerRepository;

@Service
public class CustomerService {
    @Autowired
    private CustomerRepository customerRepository;

    public List<Customer> getAllCustomers(){
        return customerRepository.getAllCustomers();
    }

    public List<Customer> getAllCustomerWithPagination(int limit, int offset){
        return customerRepository.getAllCustomerWithPagination(limit, offset);
    }

    public Customer getAllCustomerById(int id) throws CustomerNotFoundException{
        boolean customerExist = customerRepository.isCustomerExist(id);
        if (!customerExist) {
            throw new CustomerNotFoundException("Customer with id: " +id + " not found");
        }
        return customerRepository.getCustomerById(id);
    }


    public List<Orders> getCustomerByOrder(int id)throws CustomerNotFoundException{
        if (id < 0) {
            throw new InvalidIDException("invalide id " +id +" not found");
        }

        boolean customerExist = customerRepository.isCustomerExist(id);
        if(!customerExist){
            throw new CustomerNotFoundException("Customer with id: "+id+" not found");
        }
        return customerRepository.getCustomerByOrder(id);
    }
}
