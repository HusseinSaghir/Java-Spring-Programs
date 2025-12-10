package edu.wccnet.hsaghir;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderRestController {

    @Autowired
    private OrderService orderService;

    @Autowired
    private CustomerService customerService;

    // Get all orders
    @GetMapping
    public ResponseEntity<List<Order>> getAllOrders() {
        List<Order> orders = orderService.getAllOrders();
        return ResponseEntity.ok(orders);
    }

    // Get order by ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getOrderById(@PathVariable int id) {
        return orderService.getOrderById(id)
                .<ResponseEntity<?>>map(order -> ResponseEntity.ok(order))
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(new ErrorResponse(404, "Order not found with id: " + id)));
    }

    // Create new order with multiple pizzas
    @PostMapping
    public ResponseEntity<?> createOrder(@RequestBody CreateOrderRequest request) {
        // Validate customer exists
        Customer customer = customerService.getCustomerById(request.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Customer not found with id: " + request.getCustomerId()));

        // Create order
        Order order = new Order(customer);
        order.setDeliveryAddress(request.getDeliveryAddress());
        order.setDeliveryCity(request.getDeliveryCity());
        order.setDeliveryState(request.getDeliveryState());
        order.setDeliveryZip(request.getDeliveryZip());

        // Add pizzas to order
        if (request.getPizzas() != null && !request.getPizzas().isEmpty()) {
            for (CreateOrderRequest.PizzaRequest pizzaReq : request.getPizzas()) {
                Pizza pizza = new Pizza();
                pizza.setSize(pizzaReq.getSize());
                pizza.setToppings(pizzaReq.getToppings());
                order.addPizza(pizza);
            }
        }

        // Save order
        Order savedOrder = orderService.saveOrder(order);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedOrder);
    }

    // Delete order
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteOrder(@PathVariable int id) {
        if (!orderService.getOrderById(id).isPresent()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse(404, "Order not found with id: " + id));
        }
        
        orderService.deleteOrder(id);
        return ResponseEntity.ok().body("{\"message\": \"Order deleted successfully\"}");
    }
}