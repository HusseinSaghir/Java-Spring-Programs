package edu.wccnet.hsaghir.PizzaSql;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class CreateDemo {
    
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
            
            // Create first customer with 2 pizzas
            Customer customer1 = new Customer("John", "Doe", "123 Main St", 
                                             "Ann Arbor", "MI", "48104");
            
            // Create first order for customer1
            PizzaOrder order1 = new PizzaOrder();
            
            // Create pizzas for order1
            Pizza pizza1 = new Pizza("Large", "Pepperoni");
            Pizza pizza2 = new Pizza("Medium", "Veggie");
            
            // Add pizzas to order
            order1.addPizza(pizza1);
            order1.addPizza(pizza2);
            
            // Add order to customer
            customer1.addOrder(order1);
            
            // Create second customer with 1 pizza
            Customer customer2 = new Customer("Jane", "Smith", "456 Oak Ave", 
                                             "Ann Arbor", "MI", "48105");
            
            // Create order for customer2
            PizzaOrder order2 = new PizzaOrder();
            
            // Create pizza for order2
            Pizza pizza3 = new Pizza("Small", "Cheese");
            
            // Add pizza to order
            order2.addPizza(pizza3);
            
            // Add order to customer
            customer2.addOrder(order2);
            
            // Save the customers (cascade will save orders and pizzas)
            session.persist(customer1);
            session.persist(customer2);
            
            // Commit transaction
            session.getTransaction().commit();
            
            System.out.println("Customers and orders saved successfully!");
            System.out.println("Customer 1 ID: " + customer1.getId());
            System.out.println("Customer 2 ID: " + customer2.getId());
            
        } finally {
            factory.close();
        }
    }
}