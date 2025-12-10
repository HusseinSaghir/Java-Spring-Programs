package edu.wccnet.hsaghir;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @Autowired
    private CustomerService customerService;

    @Autowired
    private PizzaService pizzaService;

    @GetMapping("/customer/{customerId}")
    public String showCustomerOrders(@PathVariable int customerId, Model model) {
        Customer customer = customerService.getCustomerById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found"));
        List<Order> orders = orderService.getOrdersByCustomerId(customerId);
        
        model.addAttribute("customer", customer);
        model.addAttribute("orders", orders);
        return "order-list";
    }

    @GetMapping("/delete/{orderId}")
    public String deleteOrder(@PathVariable int orderId, @RequestParam int customerId) {
        orderService.deleteOrder(orderId);
        return "redirect:/orders/customer/" + customerId;
    }

    @GetMapping("/pizza/add")
    public String showAddPizzaForm(@RequestParam int customerId, HttpSession session, Model model) {
        Customer customer = customerService.getCustomerById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found"));
        
        // Initialize cart if not exists
        if (session.getAttribute("cart") == null) {
            session.setAttribute("cart", new ArrayList<Pizza>());
            session.setAttribute("customerId", customerId);
        }
        
        model.addAttribute("customer", customer);
        model.addAttribute("pizza", new Pizza());
        model.addAttribute("sizes", pizzaService.getSizeList());
        model.addAttribute("toppings", pizzaService.getToppingList());
        return "pizza-form";
    }

    @PostMapping("/pizza/addToCart")
    public String addPizzaToCart(@ModelAttribute Pizza pizza, 
                                 @RequestParam int customerId,
                                 @RequestParam(required = false) String[] toppings,
                                 HttpSession session) {
        @SuppressWarnings("unchecked")
        List<Pizza> cart = (List<Pizza>) session.getAttribute("cart");
        if (cart == null) {
            cart = new ArrayList<>();
            session.setAttribute("cart", cart);
        }
        
        pizza.setToppingsArray(toppings);
        cart.add(pizza);
        
        return "redirect:/orders/cart?customerId=" + customerId;
    }

    @GetMapping("/cart")
    public String showCart(@RequestParam int customerId, HttpSession session, Model model) {
        Customer customer = customerService.getCustomerById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found"));
        
        @SuppressWarnings("unchecked")
        List<Pizza> cart = (List<Pizza>) session.getAttribute("cart");
        if (cart == null) {
            cart = new ArrayList<>();
        }
        
        model.addAttribute("customer", customer);
        model.addAttribute("cart", cart);
        model.addAttribute("states", pizzaService.getStateList());
        return "cart";
    }

    @GetMapping("/cart/deletePizza/{index}")
    public String deletePizzaFromCart(@PathVariable int index, 
                                      @RequestParam int customerId,
                                      HttpSession session) {
        @SuppressWarnings("unchecked")
        List<Pizza> cart = (List<Pizza>) session.getAttribute("cart");
        if (cart != null && index >= 0 && index < cart.size()) {
            cart.remove(index);
        }
        return "redirect:/orders/cart?customerId=" + customerId;
    }

    @PostMapping("/placeOrder")
    public String placeOrder(@RequestParam int customerId,
                            @RequestParam String deliveryAddress,
                            @RequestParam String deliveryCity,
                            @RequestParam String deliveryState,
                            @RequestParam String deliveryZip,
                            HttpSession session) {
        Customer customer = customerService.getCustomerById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found"));
        
        @SuppressWarnings("unchecked")
        List<Pizza> cart = (List<Pizza>) session.getAttribute("cart");
        
        if (cart != null && !cart.isEmpty()) {
            Order order = new Order(customer);
            order.setDeliveryAddress(deliveryAddress);
            order.setDeliveryCity(deliveryCity);
            order.setDeliveryState(deliveryState);
            order.setDeliveryZip(deliveryZip);
            
            for (Pizza pizza : cart) {
                order.addPizza(pizza);
            }
            
            orderService.saveOrder(order);
            
            // Clear cart
            session.removeAttribute("cart");
        }
        
        return "redirect:/orders/customer/" + customerId;
    }
}