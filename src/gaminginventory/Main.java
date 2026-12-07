/*
 * Project: Gaming Inventory & Statistics Manager
 * File: Main.java
 * Author: Mark Gonzales
 * Course: CPSC 39
 *
 * Description:
 * Main program for the Gaming Inventory Manager.
 * Provides a menu for adding, removing, searching,
 * sorting, and displaying inventory statistics.
 *
 * Source: Developed with assistance from ChatGPT.
 */

package gaminginventory;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Create inventory and inventory manager
        Inventory inventory = new Inventory();
        InventoryManager manager =
                new InventoryManager(inventory.getItems());

        int choice = 0;

        // Keep the program running until the user exits
        while (choice != 8) {

            System.out.println("\n=================================");
            System.out.println("    GAMING INVENTORY MANAGER");
            System.out.println("=================================");
            System.out.println("1. Add Loot");
            System.out.println("2. Remove Loot");
            System.out.println("3. View Inventory");
            System.out.println("4. Search Loot");
            System.out.println("5. Sort Inventory");
            System.out.println("6. View Statistics");
            System.out.println("7. View Total Loot Entries");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");

            // Check if the user entered a number
            if (input.hasNextInt()) {
                choice = input.nextInt();
                input.nextLine();
            } else {
                System.out.println("Invalid input. Enter a number.");
                input.nextLine();
                continue;
            }

            switch (choice) {

                case 1:
                    // Add new loot
                    System.out.print("Enter loot name: ");
                    String name = input.nextLine();

                    System.out.print("Enter category: ");
                    String category = input.nextLine();

                    System.out.print("Enter quantity: ");
                    if (!input.hasNextInt()) {
                        System.out.println("Invalid quantity.");
                        input.nextLine();
                        break;
                    }
                    int quantity = input.nextInt();

                    System.out.print("Enter value per item: ");
                    if (!input.hasNextDouble()) {
                        System.out.println("Invalid value.");
                        input.nextLine();
                        break;
                    }
                    double value = input.nextDouble();
                    input.nextLine();

                    if (name.trim().isEmpty() ||
                            category.trim().isEmpty() ||
                            quantity < 0 || value < 0) {
                        System.out.println("Invalid loot information.");
                        break;
                    }

                    Loot newLoot =
                            new Loot(name, category, quantity, value);

                    inventory.addLoot(newLoot);

                    // Refresh manager so HashMap includes the new item
                    manager = new InventoryManager(inventory.getItems());

                    System.out.println("Loot added successfully!");
                    break;

                case 2:
                    // Remove loot by name
                    System.out.print("Enter loot name to remove: ");
                    String removeName = input.nextLine();

                    if (inventory.removeLoot(removeName)) {

                        manager = new InventoryManager(inventory.getItems());

                        System.out.println("Loot removed successfully!");

                    } else {
                        System.out.println("Loot not found.");
                    }
                    break;

                case 3:
                    // Display all inventory items
                    inventory.displayInventory();
                    break;

                case 4:
                    // Search for loot using linear search
                    System.out.print("Enter loot name to search: ");
                    String searchName = input.nextLine();

                    Loot found = manager.linearSearch(searchName);

                    if (found != null) {
                        System.out.println("Found: " + found);
                    } else {
                        System.out.println("Loot not found.");
                    }
                    break;

                case 5:
                    // Sort inventory alphabetically
                    manager.mergeSort();
                    System.out.println("Inventory sorted successfully!");
                    inventory.displayInventory();
                    break;

                case 6:
                    // Display inventory statistics
                    manager.displayStatistics();
                    break;

                case 7:
                    // Display number of loot entries
                    System.out.println("Total Loot Entries: "
                            + inventory.getItemCount());
                    break;

                case 8:
                    System.out.println("Thanks for using Gaming Inventory Manager!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
                    break;
            }
        }

        input.close();
    }
}