/*
 * Project: Gaming Inventory & Statistics Manager
 * File: FileManager.java
 * Author: Mark Gonzales
 * Course: CPSC 39
 *
 * Description:
 * Saves and loads gaming inventory items using CSV files.
 * Includes error handling to prevent invalid files from
 * causing problems when loading inventory data.
 *
 * Source: Assistance from ChatGPT and Gemini
 */

package gaminginventory;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class FileManager {

    /*
     * Saves inventory items to a CSV file.
     * Each line contains the item's name, category,
     * quantity, and value.
     */
    public void saveInventory(ArrayList<Loot> items, String filename) {

        try {

            PrintWriter writer = new PrintWriter(new FileWriter(filename));

            for (Loot loot : items) {

                writer.println(loot.getName() + "," +
                               loot.getCategory() + "," +
                               loot.getQuantity() + "," +
                               loot.getValue());
            }

            writer.close();

            System.out.println("Inventory saved successfully!");

        } catch (IOException e) {

            System.out.println("Error saving inventory: " + e.getMessage());
        }
    }

    /*
     * Loads inventory items from a CSV file.
     * Returns null if the file cannot be loaded correctly.
     * This prevents the main program from replacing
     * the current inventory with invalid data.
     */
    public ArrayList<Loot> loadInventory(String filename) {

        ArrayList<Loot> items = new ArrayList<Loot>();

        File file = new File(filename);

        // Check whether the file exists
        if (!file.exists()) {

            System.out.println("Error: Inventory file does not exist.");
            return null;
        }

        try {

            Scanner fileScanner = new Scanner(file);

            while (fileScanner.hasNextLine()) {

                String line = fileScanner.nextLine();

                // Ignore empty lines
                if (line.trim().isEmpty()) {
                    continue;
                }

                // Separate CSV values
                String[] data = line.split(",", -1);

                // Check that each line has four values
                if (data.length != 4) {

                    System.out.println("Error: Invalid CSV format.");
                    fileScanner.close();
                    return null;
                }

                String name = data[0].trim();
                String category = data[1].trim();

                int quantity = Integer.parseInt(data[2].trim());
                double value = Double.parseDouble(data[3].trim());

                // Check for invalid item information
                if (name.isEmpty() ||
                        category.isEmpty() ||
                        quantity < 0 ||
                        value < 0 ||
                        !Double.isFinite(value)) {

                    System.out.println("Error: Invalid loot information.");
                    fileScanner.close();
                    return null;
                }

                Loot loot = new Loot(name, category, quantity, value);

                items.add(loot);
            }

            fileScanner.close();

            System.out.println("Inventory loaded successfully!");

            return items;

        } catch (IOException e) {

            System.out.println("Error loading inventory: " + e.getMessage());

        } catch (NumberFormatException e) {

            System.out.println("Error: Invalid number in CSV file.");
        }

        // Return null when loading fails
        return null;
    }
}