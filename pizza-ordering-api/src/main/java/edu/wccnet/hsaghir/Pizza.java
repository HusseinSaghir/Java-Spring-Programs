package edu.wccnet.hsaghir;

import com.fasterxml.jackson.annotation.JsonIgnore;

import javax.persistence.*;
import javax.validation.constraints.NotEmpty;

@Entity
@Table(name = "pizzas")
public class Pizza {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @JsonIgnore  // Prevents circular reference
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id")
    private Order order;

    @NotEmpty(message = "Pizza size must be selected")
    private String size;

    @Column(length = 1000)
    private String toppings;

    // Constructors
    public Pizza() {
    }

    public Pizza(String size, String[] toppings) {
        this.size = size;
        this.setToppingsArray(toppings);
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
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

    // Helper methods for array conversion
    public String[] getToppingsArray() {
        if (toppings == null || toppings.isEmpty()) {
            return new String[0];
        }
        return toppings.split(",");
    }

    public void setToppingsArray(String[] toppingsArray) {
        if (toppingsArray == null || toppingsArray.length == 0) {
            this.toppings = "";
        } else {
            this.toppings = String.join(",", toppingsArray);
        }
    }
}