package edu.wccnet.hsaghir;

import java.util.List;

public class PizzaService {

    private List<String> stateList;
    private List<String> sizeList;
    private List<String> toppingList;

    public PizzaService() {
    }

    // Getters and Setters for Bean Properties
    public List<String> getStateList() {
        return stateList;
    }

    public void setStateList(List<String> stateList) {
        this.stateList = stateList;
    }

    public List<String> getSizeList() {
        return sizeList;
    }

    public void setSizeList(List<String> sizeList) {
        this.sizeList = sizeList;
    }

    public List<String> getToppingList() {
        return toppingList;
    }

    public void setToppingList(List<String> toppingList) {
        this.toppingList = toppingList;
    }

    // Service Methods
    public boolean validateOrder(String name, String street, String city, String zip) {
        return name != null && !name.isEmpty() &&
               street != null && !street.isEmpty() &&
               city != null && !city.isEmpty() &&
               zip != null && zip.matches("^[0-9]{5}$");
    }

}