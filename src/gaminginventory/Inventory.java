/*
 * Project: Gaming Inventory & Statistics Manager
 * File: Inventory.java
 * Author: Mark Gonzales
 * Course: CPSC 39
 *
 * Description:
 * Manages loot items using an ArrayList.
 * Uses a LinkedList to track inventory activity.
 * Prevents duplicate loot entries.
 *
 * Source: Assistance from ChatGPT and Gemini
 */

package gaminginventory;

import java.util.ArrayList;
import java.util.LinkedList;

public class Inventory {

    // Stores all loot items
    private ArrayList<Loot> items;

    // Stores inventory activity history
    private LinkedList<String> history;

    // Constructor
    public Inventory() {
        items = new ArrayList<Loot>();
        history = new LinkedList<String>();
    }

    // Adds loot to the inventory
    public boolean addLoot(Loot loot) {

        // Check if the item already exists
        for (Loot item : items) {

            if (item.getName().trim().equalsIgnoreCase(
                    loot.getName().trim())) {

                System.out.println("This loot already exists in your inventory.");
                return false;
            }
        }

        items.add(loot);

        // Record the action
        history.add("Added: " + loot.getName());

        return true;
    }

    // Removes loot by name
    public boolean removeLoot(String name) {

        for (int i = 0; i < items.size(); i++) {

            if (items.get(i).getName().trim().equalsIgnoreCase(name.trim())) {

                history.add("Removed: " + items.get(i).getName());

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

    // Returns the number of different loot entries
    public int getItemCount() {
        return items.size();
    }

    // Returns the inventory collection
    public ArrayList<Loot> getItems() {
        return items;
    }

    // Displays inventory activity history
    public void displayHistory() {

        System.out.println("\n===== INVENTORY HISTORY =====");

        if (history.isEmpty()) {
            System.out.println("No inventory activity yet.");

        } else {

            for (String action : history) {
                System.out.println(action);
            }
        }
    }
}