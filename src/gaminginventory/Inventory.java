/*
 * Project: Gaming Inventory & Statistics Manager
 * File: Inventory.java
 * Author: Mark Gonzales
 * Course: CPSC 39
 *
 * Description:
 * Manages a collection of loot items using an ArrayList.
 * Allows items to be added, removed, and displayed.
 */

package gaminginventory;

import java.util.ArrayList;

public class Inventory {

    // Stores all loot items
    private ArrayList<Loot> items;

    // Constructor
    public Inventory() {
        items = new ArrayList<Loot>();
    }

    // Adds loot to the inventory
    public void addLoot(Loot loot) {
        items.add(loot);
    }

    // Removes loot by name
    public boolean removeLoot(String name) {

        for (int i = 0; i < items.size(); i++) {

            if (items.get(i).getName().equalsIgnoreCase(name)) {
                items.remove(i);
                return true;
            }
        }

        return false;
    }

    // Displays all loot
    public void displayInventory() {

        if (items.isEmpty()) {
            System.out.println("Your inventory is empty.");
        } else {

            System.out.println("\n===== YOUR INVENTORY =====");

            for (Loot loot : items) {
                System.out.println(loot);
            }
        }
    }

    // Returns number of different loot entries
    public int getItemCount() {
        return items.size();
    }
    
 // Returns the inventory's loot collection
    public ArrayList<Loot> getItems() {
        return items;
    }
}