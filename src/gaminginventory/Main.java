/*
 * Project: Gaming Inventory & Statistics Manager
 * File: Main.java
 * Author: Mark Gonzales
 * Course: CPSC 39
 *
 * Description:
 * Main class used to test the gaming inventory system.
 */

package gaminginventory;

public class Main {

    public static void main(String[] args) {

        // Create inventory
        Inventory inventory = new Inventory();

        // Create loot objects
        Loot sword = new Loot("Dragon Scimitar", "Weapon", 2, 60000);
        Loot armor = new Loot("Rune Platebody", "Armor", 1, 38000);
        Loot food = new Loot("Lobster", "Food", 100, 150);

        // Add loot to inventory
        inventory.addLoot(sword);
        inventory.addLoot(armor);
        inventory.addLoot(food);

        // Display inventory
        inventory.displayInventory();

        // Remove an item
        System.out.println("\nRemoving Rune Platebody...");
        inventory.removeLoot("Rune Platebody");

        // Display updated inventory
        inventory.displayInventory();

        // Display item count
        System.out.println("\nTotal loot entries: " + inventory.getItemCount());
    }
}