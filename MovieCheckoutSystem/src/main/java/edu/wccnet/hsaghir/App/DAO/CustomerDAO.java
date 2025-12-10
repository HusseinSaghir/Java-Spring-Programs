package edu.wccnet.hsaghir.App.DAO;

import edu.wccnet.hsaghir.App.Entity.Customer;
import java.util.List;

public interface CustomerDAO {
    List<Customer> getAllCustomers();
    Customer getCustomerById(int id);
    void saveCustomer(Customer customer);
}