package edu.wccnet.hsaghir;

import java.util.List;
import java.util.Optional;

public interface CustomerRepository {
    Customer save(Customer customer);
    Optional<Customer> findById(int id);
    List<Customer> findAll();
    void deleteById(int id);
    boolean existsById(int id);
}