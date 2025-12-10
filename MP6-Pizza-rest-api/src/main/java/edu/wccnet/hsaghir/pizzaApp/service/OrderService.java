package edu.wccnet.hsaghir.pizzaApp.service;

import java.util.List;

import edu.wccnet.hsaghir.pizzaApp.entity.Order;

public interface OrderService {

	public List<Order> getOrders();

	public void saveOrder(Order theOrder);

	public Order getOrder(int id);

	public void deleteOrder(int id);
}