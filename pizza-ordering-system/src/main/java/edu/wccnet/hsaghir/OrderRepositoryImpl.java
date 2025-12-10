package edu.wccnet.hsaghir;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.util.List;
import java.util.Optional;

@Repository
@Transactional
public class OrderRepositoryImpl implements OrderRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public Order save(Order order) {
        if (order.getId() == 0) {
            entityManager.persist(order);
            return order;
        } else {
            return entityManager.merge(order);
        }
    }

    @Override
    public Optional<Order> findById(int id) {
        try {
            Order order = entityManager.createQuery(
                    "SELECT o FROM Order o LEFT JOIN FETCH o.pizzas WHERE o.id = :id", Order.class)
                    .setParameter("id", id)
                    .getSingleResult();
            return Optional.ofNullable(order);
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    @Override
    public List<Order> findAll() {
        return entityManager.createQuery("SELECT DISTINCT o FROM Order o LEFT JOIN FETCH o.pizzas ORDER BY o.orderDate DESC", Order.class)
                .getResultList();
    }

    @Override
    public List<Order> findByCustomerId(int customerId) {
        return entityManager.createQuery(
                "SELECT DISTINCT o FROM Order o LEFT JOIN FETCH o.pizzas WHERE o.customer.id = :customerId ORDER BY o.orderDate DESC", Order.class)
                .setParameter("customerId", customerId)
                .getResultList();
    }

    @Override
    public void deleteById(int id) {
        Order order = entityManager.find(Order.class, id);
        if (order != null) {
            entityManager.remove(order);
        }
    }

    @Override
    public boolean existsById(int id) {
        Long count = entityManager.createQuery("SELECT COUNT(o) FROM Order o WHERE o.id = :id", Long.class)
                .setParameter("id", id)
                .getSingleResult();
        return count > 0;
    }
}