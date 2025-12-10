package edu.wccnet.hsaghir.pizzaApp.service;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import edu.wccnet.hsaghir.pizzaApp.controller.OrderNotFoundException;
import edu.wccnet.hsaghir.pizzaApp.dao.OrderDAO;
import edu.wccnet.hsaghir.pizzaApp.entity.Order;

@Service
public class OrderServiceImpl implements OrderService {

	@Autowired
	private OrderDAO orderDAO;
	
	@Override
	@Transactional
	public List<Order> getOrders() {
		return orderDAO.getOrders();
	}

	@Override
	@Transactional
	public void saveOrder(Order theOrder) {
		orderDAO.saveOrder(theOrder);
	}
	
	@Override
	@Transactional
	public Order getOrder(int id) {
		Order order = orderDAO.getOrder(id);
		
		if (order == null) {
			throw new OrderNotFoundException("Order id not found. Id: " + id);
		}
		
		return order;
	}

	@Override
	@Transactional
	public void deleteOrder(int id) {
		Order order = orderDAO.getOrder(id);
		
		if (order == null) {
			throw new OrderNotFoundException("Order id not found. Id: " + id);
		}
		
		orderDAO.deleteOrder(id);
	}
}