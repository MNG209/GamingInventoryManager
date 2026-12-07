/*
 * Project: Gaming Inventory & Statistics Manager
 * File: FileManager.java
 * Author: Mark Gonzales
 * Course: CPSC 39
 *
 * Description:
 * Saves and loads gaming inventory items using CSV files.
 *
 * Source: Developed with assistance from ChatGPT.
 */

package gaminginventory;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class FileManager {

    // Saves inventory items to a CSV file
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

    // Loads inventory items from a CSV file
    public ArrayList<Loot> loadInventory(String filename) {

        ArrayList<Loot> items = new ArrayList<Loot>();

        try {
            Scanner fileScanner = new Scanner(new File(filename));

            while (fileScanner.hasNextLine()) {

                String line = fileScanner.nextLine();
                String[] data = line.split(",");

                if (data.length == 4) {

                    String name = data[0];
                    String category = data[1];

                    int quantity = Integer.parseInt(data[2]);
                    double value = Double.parseDouble(data[3]);

                    Loot loot = new Loot(name, category, quantity, value);

                    items.add(loot);
                }
            }

            fileScanner.close();

            System.out.println("Inventory loaded successfully!");

        } catch (IOException e) {
            System.out.println("Error loading inventory: " + e.getMessage());

        } catch (NumberFormatException e) {
            System.out.println("Error reading inventory data.");
        }

        return items;
    }
}