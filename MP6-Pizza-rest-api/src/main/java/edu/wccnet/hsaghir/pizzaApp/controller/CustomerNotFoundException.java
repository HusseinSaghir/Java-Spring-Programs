package edu.wccnet.hsaghir.pizzaApp.controller;

public class CustomerNotFoundException extends RuntimeException {

	public CustomerNotFoundException(String msg) {
		super(msg);
	}
}