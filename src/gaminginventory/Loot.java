/*
 * Project: Gaming Inventory & Statistics Manager
 * File: Loot.java
 * Author: Mark Gonzales
 * Course: CPSC 39
 * 
 * Description:
 * Represents a loot item in the gaming inventory.
 * Stores the  items name, category, quantity, and value.
 */

package gaminginventory;

public class Loot {
	
	// Instance variables
	private String name;
	private String category;
	private int quantity;
	private double value;
	
	// Constructor
    public Loot(String name, String category, int quantity, double value) {
        this.name = name;
        this.category = category;
        this.quantity = quantity;
        this.value = value;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getValue() {
        return value;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setValue(double value) {
        this.value = value;
    }

    // Displays loot information
    @Override
    public String toString() {
        return "Name: " + name +
               " | Category: " + category +
               " | Quantity: " + quantity +
               " | Value: " + value;
    }
}
