package edu.wccnet.hsaghir;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.util.List;
import java.util.Optional;

@Repository
@Transactional
public class CustomerRepositoryImpl implements CustomerRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public Customer save(Customer customer) {
        if (customer.getId() == null) {
            entityManager.persist(customer);
            return customer;
        } else {
            return entityManager.merge(customer);
        }
    }

    @Override
    public Optional<Customer> findById(int id) {
        Customer customer = entityManager.find(Customer.class, id);
        return Optional.ofNullable(customer);
    }

    @Override
    public List<Customer> findAll() {
        return entityManager.createQuery("SELECT c FROM Customer c ORDER BY c.lastName, c.firstName", Customer.class)
                .getResultList();
    }

    @Override
    public void deleteById(int id) {
        Customer customer = entityManager.find(Customer.class, id);
        if (customer != null) {
            entityManager.remove(customer);
        }
    }

    @Override
    public boolean existsById(int id) {
        int count = entityManager.createQuery("SELECT COUNT(c) FROM Customer c WHERE c.id = :id", int.class)
                .setParameter("id", id)
                .getSingleResult();
        return count > 0;
    }
}