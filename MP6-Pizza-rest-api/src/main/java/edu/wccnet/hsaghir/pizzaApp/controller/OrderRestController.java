package edu.wccnet.hsaghir.pizzaApp.controller;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import edu.wccnet.hsaghir.pizzaApp.entity.Customer;
import edu.wccnet.hsaghir.pizzaApp.entity.Order;
import edu.wccnet.hsaghir.pizzaApp.entity.Pizza;
import edu.wccnet.hsaghir.pizzaApp.service.CustomerService;
import edu.wccnet.hsaghir.pizzaApp.service.OrderService;

@RestController
@RequestMapping("/api")
public class OrderRestController {

	@Autowired
	private OrderService orderService;
	
	@Autowired
	private CustomerService customerService;

	@GetMapping("/orders")
	public List<Order> getOrders() {
		return orderService.getOrders();
	}

	@GetMapping("/orders/{orderId}") 
	public Order getOrder(@PathVariable int orderId) {
		return orderService.getOrder(orderId);
	}
	
	@PostMapping("/orders")
	public Order addOrder(@RequestBody Order order) {
		order.setId(0);
		
		// Set the order date if not provided
		if (order.getOrderDate() == null) {
			order.setOrderDate(new Date());
		}
		
		// Get the customer and associate with order
		if (order.getCustomer() != null && order.getCustomer().getId() != 0) {
			Customer customer = customerService.getCustomer(order.getCustomer().getId());
			order.setCustomer(customer);
		}
		
		// Associate pizzas with the order
		if (order.getPizzas() != null) {
			for (Pizza pizza : order.getPizzas()) {
				pizza.setOrder(order);
			}
		}
		
		orderService.saveOrder(order);
		return order;
	}
	
	@PutMapping("/orders")
	public Order updateOrder(@RequestBody Order order) {
		// Get the customer and associate with order
		if (order.getCustomer() != null && order.getCustomer().getId() != 0) {
			Customer customer = customerService.getCustomer(order.getCustomer().getId());
			order.setCustomer(customer);
		}
		
		// Associate pizzas with the order
		if (order.getPizzas() != null) {
			for (Pizza pizza : order.getPizzas()) {
				pizza.setOrder(order);
			}
		}
		
		orderService.saveOrder(order);
		return order;
	}
	
	@DeleteMapping("/orders/{orderId}")
	public String deleteOrder(@PathVariable int orderId) {
		orderService.deleteOrder(orderId);
		return "Deleted order id - " + orderId;
	}
	
	@ExceptionHandler
	public ResponseEntity<ErrorResponse> handleException(OrderNotFoundException e) {
		ErrorResponse error = new ErrorResponse();
		error.setMessage(e.getMessage());
		error.setStatus(HttpStatus.NOT_FOUND.value());
		error.setTimeStamp(System.currentTimeMillis());
		
		return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler
	public ResponseEntity<ErrorResponse> handleException(CustomerNotFoundException e) {
		ErrorResponse error = new ErrorResponse();
		error.setMessage(e.getMessage());
		error.setStatus(HttpStatus.NOT_FOUND.value());
		error.setTimeStamp(System.currentTimeMillis());
		
		return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler
	public ResponseEntity<ErrorResponse> handleException(Exception e) {
		ErrorResponse error = new ErrorResponse();
		error.setMessage(e.getMessage());
		error.setStatus(HttpStatus.BAD_REQUEST.value());
		error.setTimeStamp(System.currentTimeMillis());
		
		return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
	}
}