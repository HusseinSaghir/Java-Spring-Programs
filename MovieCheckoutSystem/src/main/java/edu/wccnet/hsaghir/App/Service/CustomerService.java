package edu.wccnet.hsaghir.App.Service;

import edu.wccnet.hsaghir.App.Entity.Customer;
import java.util.List;

public interface CustomerService {
    List<Customer> getAllCustomers();
    Customer getCustomerById(int id);
}