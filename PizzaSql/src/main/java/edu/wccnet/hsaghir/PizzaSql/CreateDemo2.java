package edu.wccnet.hsaghir.PizzaSql;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class CreateDemo2 {
    
    public static void main(String[] args) {
        
        // Create session factory
        SessionFactory factory = new Configuration()
                                .configure("hibernate.cfg.xml")
                                .addAnnotatedClass(Customer.class)
                                .addAnnotatedClass(PizzaOrder.class)
                                .addAnnotatedClass(Pizza.class)
                                .buildSessionFactory();
        
        // Create session
        Session session = factory.getCurrentSession();
        
        try {
            // Start a transaction
            session.beginTransaction();
            
            // Retrieve the first customer (assuming ID = 3)
            int customerId = 3;
            Customer customer = session.get(Customer.class, customerId);
            
            if (customer != null) {
                System.out.println("Retrieved customer: " + customer);
                
                // Create a new order for this customer
                PizzaOrder newOrder = new PizzaOrder();
                
                // Create pizzas for the new order
                Pizza pizza1 = new Pizza("Large", "Supreme");
                Pizza pizza2 = new Pizza("Medium", "Hawaiian");
                
                // Add pizzas to the order
                newOrder.addPizza(pizza1);
                newOrder.addPizza(pizza2);
                
                // Add the order to the customer
                customer.addOrder(newOrder);
                
                // Save the order (customer already exists, so we just save the order)
                session.persist(newOrder);
                
                // Commit transaction
                session.getTransaction().commit();
                
                System.out.println("New order created successfully for customer: " + 
                                   customer.getFirstName() + " " + customer.getLastName());
                System.out.println("New Order ID: " + newOrder.getId());
                
            } else {
                System.out.println("Customer with ID " + customerId + " not found!");
            }
            
        } finally {
            factory.close();
        }
    }
}