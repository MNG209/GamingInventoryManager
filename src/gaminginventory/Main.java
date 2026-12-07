/*
 * Project: Gaming Inventory & Statistics Manager
 * File: Main.java
 * Author: Mark Gonzales
 * Course: CPSC 39
 *
 * Description:
 * Main menu for the gaming inventory application.
 * Allows users to add, remove, search, sort, save,
 * load, and track gaming loot.
 *
 * Source: Developed with assistance from ChatGPT.
 */

package gaminginventory;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Create inventory and managers
        Inventory inventory = new Inventory();

        InventoryManager manager =
                new InventoryManager(inventory.getItems());

        FileManager fileManager = new FileManager();

        // Location of the CSV file
        String filename = "src/Loot.csv";

        int choice = 0;

        // Keep the program running until the user exits
        while (choice != 12) {

            System.out.println("\n=================================");
            System.out.println("    GAMING INVENTORY MANAGER");
            System.out.println("=================================");
            System.out.println("1. Add Loot");
            System.out.println("2. Remove Loot");
            System.out.println("3. View Inventory");
            System.out.println("4. Linear Search");
            System.out.println("5. HashMap Search");
            System.out.println("6. Sort Inventory");
            System.out.println("7. View Statistics");
            System.out.println("8. View Total Loot Entries");
            System.out.println("9. Save Inventory");
            System.out.println("10. Load Inventory");
            System.out.println("11. View Inventory History");
            System.out.println("12. Exit");
            System.out.print("Enter your choice: ");

            // Validate menu input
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

                    // Check for invalid loot information
                    if (name.trim().isEmpty() ||
                            category.trim().isEmpty() ||
                            name.contains(",") ||
                            category.contains(",") ||
                            quantity < 0 ||
                            value < 0 ||
                            !Double.isFinite(value)) {

                        System.out.println("Invalid loot information.");
                        break;
                    }

                    Loot newLoot =
                            new Loot(name, category, quantity, value);

                    inventory.addLoot(newLoot);

                    // Refresh HashMap after adding loot
                    manager = new InventoryManager(inventory.getItems());

                    System.out.println("Loot added successfully!");
                    break;

                case 2:
                    // Remove loot
                    System.out.print("Enter loot name to remove: ");
                    String removeName = input.nextLine();

                    if (inventory.removeLoot(removeName)) {

                        // Refresh HashMap after removing loot
                        manager = new InventoryManager(inventory.getItems());

                        System.out.println("Loot removed successfully!");

                    } else {
                        System.out.println("Loot not found.");
                    }
                    break;

                case 3:
                    // Display inventory
                    inventory.displayInventory();
                    break;

                case 4:
                    // Linear search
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
                    // HashMap search
                    System.out.print("Enter loot name to search: ");
                    String hashName = input.nextLine();

                    Loot hashResult = manager.hashSearch(hashName);

                    if (hashResult != null) {
                        System.out.println("Found: " + hashResult);

                    } else {
                        System.out.println("Loot not found.");
                    }
                    break;

                case 6:
                    // Sort inventory using merge sort
                    manager.mergeSort();

                    System.out.println("Inventory sorted successfully!");
                    inventory.displayInventory();
                    break;

                case 7:
                    // Display inventory statistics
                    manager.displayStatistics();
                    break;

                case 8:
                    // Display number of loot entries
                    System.out.println("Total Loot Entries: "
                            + inventory.getItemCount());
                    break;

                case 9:
                    // Save inventory to CSV
                    fileManager.saveInventory(
                            inventory.getItems(), filename);
                    break;

                case 10:
                    // Load inventory from CSV
                    ArrayList<Loot> loadedItems =
                            fileManager.loadInventory(filename);

                    // Only update inventory if loading succeeded
                    if (loadedItems != null) {

                        inventory.getItems().clear();

                        for (Loot loot : loadedItems) {
                            inventory.addLoot(loot);
                        }

                        // Refresh HashMap after loading
                        manager = new InventoryManager(inventory.getItems());

                        System.out.println("Inventory updated from CSV.");

                    } else {

                        System.out.println(
                                "Inventory was not changed because loading failed.");
                    }
                    break;

                case 11:
                    // Display LinkedList activity history
                    inventory.displayHistory();
                    break;

                case 12:
                    // Exit program
                    System.out.println(
                            "Thanks for using Gaming Inventory Manager!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
                    break;
            }
        }

        input.close();
    }
}