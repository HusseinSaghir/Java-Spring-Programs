package edu.wccnet.hsaghir.pizzaApp.dao;

import java.util.List;

import edu.wccnet.hsaghir.pizzaApp.entity.Order;

public interface OrderDAO {

	public List<Order> getOrders();

	public void saveOrder(Order theOrder);

	public Order getOrder(int id);

	public void deleteOrder(int id);
}