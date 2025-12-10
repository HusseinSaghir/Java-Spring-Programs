package edu.wccnet.hsaghir.pizzaApp.controller;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import edu.wccnet.hsaghir.pizzaApp.entity.Customer;
import edu.wccnet.hsaghir.pizzaApp.entity.Order;
import edu.wccnet.hsaghir.pizzaApp.entity.Pizza;
import edu.wccnet.hsaghir.pizzaApp.service.CustomerService;
import edu.wccnet.hsaghir.pizzaApp.service.OrderService;

@Controller
@RequestMapping("/pizza")
public class PizzaMainController {
	
	@Autowired
	private CustomerService customerService;
	
	@Autowired
	private OrderService orderService;
	
	@GetMapping("/home")
	public String showHome() {
		return "home";
	}
	
	@GetMapping("/order")
	public String showOrderForm() {
		return "pizza-order";
	}
	
	@GetMapping("/test")
	public String test(Model model) {
		List<Customer> customers = customerService.getCustomers();
		model.addAttribute("customers", customers);
		return "customer-list";
	}
	
	@PostMapping("/processOrder")
	public String processOrder(
			@RequestParam("firstName") String firstName,
			@RequestParam("lastName") String lastName,
			@RequestParam("email") String email,
			@RequestParam("phone") String phone,
			@RequestParam("address") String address,
			@RequestParam("size") String size,
			@RequestParam(value = "toppings", required = false) String[] toppings,
			Model model) {
		
		Customer customer = new Customer(firstName, lastName, email, phone, address);
		customerService.saveCustomer(customer);
		
		String toppingsList = (toppings != null) ? String.join(", ", toppings) : "Cheese only";
		Pizza pizza = new Pizza(size, toppingsList);
		
		Order order = new Order(new Date());
		order.setCustomer(customer);
		order.getPizzas().add(pizza);
		pizza.setOrder(order);
		
		orderService.saveOrder(order);
		
		model.addAttribute("customer", customer);
		model.addAttribute("order", order);
		model.addAttribute("pizza", pizza);
		
		return "order-confirmation";
	}
	
	@GetMapping("/customers")
	public String listCustomers(Model model) {
		List<Customer> customers = customerService.getCustomers();
		model.addAttribute("customers", customers);
		return "customer-list";
	}
	
	@GetMapping("/customer/{customerId}/orders")
	public String viewCustomerOrders(@PathVariable int customerId, Model model) {
		Customer customer = customerService.getCustomer(customerId);
		List<Order> orders = orderService.getOrders();
		
		orders.removeIf(order -> order.getCustomer().getId() != customerId);
		
		model.addAttribute("customer", customer);
		model.addAttribute("orders", orders);
		return "order-list";
	}
	
	@GetMapping("/customer/update/{customerId}")
	public String showUpdateForm(@PathVariable int customerId, Model model) {
		Customer customer = customerService.getCustomer(customerId);
		model.addAttribute("customer", customer);
		return "update-customer";
	}
	
	@PostMapping("/customer/processUpdate")
	public String updateCustomer(@ModelAttribute("customer") Customer customer) {
		customerService.saveCustomer(customer);
		return "redirect:/pizza/customers";
	}
	
	@GetMapping("/customer/delete/{customerId}")
	public String deleteCustomer(@PathVariable int customerId) {
		customerService.deleteCustomer(customerId);
		return "redirect:/pizza/customers";
	}
	
	@GetMapping("/order/delete/{orderId}")
	public String deleteOrder(@PathVariable int orderId, @RequestParam int customerId) {
		orderService.deleteOrder(orderId);
		return "redirect:/pizza/customer/" + customerId + "/orders";
	}
}