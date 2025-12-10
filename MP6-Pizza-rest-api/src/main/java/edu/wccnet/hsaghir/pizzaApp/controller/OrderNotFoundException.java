package edu.wccnet.hsaghir.pizzaApp.controller;

public class OrderNotFoundException extends RuntimeException {

	public OrderNotFoundException(String msg) {
		super(msg);
	}
}