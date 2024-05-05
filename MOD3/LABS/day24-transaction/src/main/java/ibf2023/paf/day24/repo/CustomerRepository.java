package ibf2023.paf.day24.repo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import ibf2023.paf.day24.model.Customer;

@Repository
public class CustomerRepository implements Queries{
    @Autowired
    private JdbcTemplate template;

    public void saveCustomer(Customer customer){
        template.update(SAVE_CUSTOMERS, customer.getCustomer_id(), customer.getName(), customer.getEmail());
   
    }
}
