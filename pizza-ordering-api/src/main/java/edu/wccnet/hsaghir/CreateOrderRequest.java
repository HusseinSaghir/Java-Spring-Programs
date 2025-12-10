package edu.wccnet.hsaghir;

import java.util.List;

public class CreateOrderRequest {
    
    private int customerId;
    private String deliveryAddress;
    private String deliveryCity;
    private String deliveryState;
    private String deliveryZip;
    private List<PizzaRequest> pizzas;

    // Constructors
    public CreateOrderRequest() {
    }

    // Getters and Setters
    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public void setDeliveryAddress(String deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }

    public String getDeliveryCity() {
        return deliveryCity;
    }

    public void setDeliveryCity(String deliveryCity) {
        this.deliveryCity = deliveryCity;
    }

    public String getDeliveryState() {
        return deliveryState;
    }

    public void setDeliveryState(String deliveryState) {
        this.deliveryState = deliveryState;
    }

    public String getDeliveryZip() {
        return deliveryZip;
    }

    public void setDeliveryZip(String deliveryZip) {
        this.deliveryZip = deliveryZip;
    }

    public List<PizzaRequest> getPizzas() {
        return pizzas;
    }

    public void setPizzas(List<PizzaRequest> pizzas) {
        this.pizzas = pizzas;
    }

    // Inner class for Pizza data
    public static class PizzaRequest {
        private String size;
        private String toppings;

        public PizzaRequest() {
        }

        public String getSize() {
            return size;
        }

        public void setSize(String size) {
            this.size = size;
        }

        public String getToppings() {
            return toppings;
        }

        public void setToppings(String toppings) {
            this.toppings = toppings;
        }
    }
}