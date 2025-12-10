package edu.wccnet.hsaghir.PizzaSql;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import java.util.List;
import java.util.Scanner;

public class DeleteDemo {
    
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
        
        Scanner scanner = new Scanner(System.in);
        
        try {
            // Start a transaction
            session.beginTransaction();
            
            // Fetch all orders
            List<PizzaOrder> orders = session.createQuery("from PizzaOrder", PizzaOrder.class).getResultList();
            
            System.out.println("=== All Orders ===");
            for (PizzaOrder order : orders) {
                System.out.println("Order ID: " + order.getId() + 
                                   ", Customer: " + order.getCustomer().getFirstName() + 
                                   " " + order.getCustomer().getLastName());
                System.out.println("  Pizzas:");
                for (Pizza pizza : order.getPizzas()) {
                    System.out.println("    - " + pizza);
                }
                System.out.println();
            }
            
            // Prompt user to pick an order to delete
            System.out.print("Enter order ID to delete: ");
            int orderId = scanner.nextInt();
            
            // Fetch the selected order
            PizzaOrder orderToDelete = session.get(PizzaOrder.class, orderId);
            
            if (orderToDelete != null) {
                // Get customer reference before deleting
                Customer customer = orderToDelete.getCustomer();
                
                // Remove the order from the customer's list (important for bidirectional relationship)
                if (customer != null && customer.getOrders() != null) {
                    customer.getOrders().remove(orderToDelete);
                }
                
                // Delete the order (pizzas will be deleted automatically due to orphanRemoval = true)
                session.remove(orderToDelete);
                
                // Commit transaction
                session.getTransaction().commit();
                
                System.out.println("Order ID " + orderId + " deleted successfully!");
                System.out.println("Customer was not affected.");
                
            } else {
                System.out.println("Order with ID " + orderId + " not found!");
            }
            
        } finally {
            scanner.close();
            factory.close();
        }
    }
}