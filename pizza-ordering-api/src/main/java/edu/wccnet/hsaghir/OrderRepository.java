package edu.wccnet.hsaghir;

import java.util.List;
import java.util.Optional;

public interface OrderRepository {
    Order save(Order order);
    Optional<Order> findById(int id);
    List<Order> findAll();
    List<Order> findByCustomerId(int customerId);
    void deleteById(int id);
    boolean existsById(int id);
}
