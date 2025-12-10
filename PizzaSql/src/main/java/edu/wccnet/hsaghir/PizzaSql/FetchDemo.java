package edu.wccnet.hsaghir.PizzaSql;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import java.util.List;
import java.util.Scanner;

public class FetchDemo {
    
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
            
            // Fetch all customers
            List<Customer> customers = session.createQuery("from Customer", Customer.class).getResultList();
            
            System.out.println("=== All Customers ===");
            for (Customer customer : customers) {
                System.out.println(customer);
            }
            
            // Prompt user to pick a customer
            System.out.print("\nEnter customer ID to view their orders: ");
            int customerId = scanner.nextInt();
            
            // Fetch the selected customer
            Customer selectedCustomer = session.get(Customer.class, customerId);
            
            if (selectedCustomer != null) {
                System.out.println("\n=== Customer Details ===");
                System.out.println(selectedCustomer);
                
                System.out.println("\n=== Orders for " + selectedCustomer.getFirstName() + 
                                   " " + selectedCustomer.getLastName() + " ===");
                
                List<PizzaOrder> orders = selectedCustomer.getOrders();
                
                if (orders != null && !orders.isEmpty()) {
                    for (PizzaOrder order : orders) {
                        System.out.println("\nOrder ID: " + order.getId());
                        System.out.println("Pizzas:");
                        for (Pizza pizza : order.getPizzas()) {
                            System.out.println("  - " + pizza);
                        }
                    }
                } else {
                    System.out.println("No orders found for this customer.");
                }
                
            } else {
                System.out.println("Customer with ID " + customerId + " not found!");
            }
            
            // Commit transaction
            session.getTransaction().commit();
            
        } finally {
            scanner.close();
            factory.close();
        }
    }
}