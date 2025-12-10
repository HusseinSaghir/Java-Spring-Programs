package edu.wccnet.hsaghir.pizzaApp.service;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import edu.wccnet.hsaghir.pizzaApp.controller.CustomerNotFoundException;
import edu.wccnet.hsaghir.pizzaApp.dao.CustomerDAO;
import edu.wccnet.hsaghir.pizzaApp.entity.Customer;

@Service
public class CustomerServiceImpl implements CustomerService {

	@Autowired
	private CustomerDAO customerDAO;
	
	@Override
	@Transactional
	public List<Customer> getCustomers() {
		return customerDAO.getCustomers();
	}

	@Override
	@Transactional
	public void saveCustomer(Customer theCustomer) {
		customerDAO.saveCustomer(theCustomer);
	}
	
	@Override
	@Transactional
	public Customer getCustomer(int id) {
		Customer customer = customerDAO.getCustomer(id);
		
		if (customer == null) {
			throw new CustomerNotFoundException("Customer id not found. Id: " + id);
		}
		
		return customer;
	}

	@Override
	@Transactional
	public void deleteCustomer(int id) {
		Customer customer = customerDAO.getCustomer(id);
		
		if (customer == null) {
			throw new CustomerNotFoundException("Customer id not found. Id: " + id);
		}
		
		customerDAO.deleteCustomer(id);
	}
}