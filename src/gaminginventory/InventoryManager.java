/*
 * Project: Gaming Inventory & Statistics Manager
 * File: InventoryManager.java
 * Author: Mark Gonzales
 * Course: CPSC 39
 *
 * Description:
 * Handles searching, sorting, and statistics for loot items.
 * Uses a HashMap for faster searching and implements
 * linear search and recursive merge sort.
 *
 * Source: Assistance from ChatGPT and Gemini
 */

package gaminginventory;

import java.util.ArrayList;
import java.util.HashMap;

public class InventoryManager {

    // Stores loot items
    private ArrayList<Loot> items;

    // HashMap for searching loot by name
    private HashMap<String, Loot> lootMap;

    // Constructor
    public InventoryManager(ArrayList<Loot> items) {

        this.items = items;
        lootMap = new HashMap<String, Loot>();

        // Add existing loot to the HashMap
        for (Loot loot : items) {
            lootMap.put(loot.getName().trim().toLowerCase(), loot);
        }
    }

    /*
     * Algorithm: Linear Search
     * Searches through the inventory for a matching item name.
     * Time Complexity: O(n)
     */
    public Loot linearSearch(String name) {

        for (Loot loot : items) {

            if (loot.getName().trim().equalsIgnoreCase(name.trim())) {
                return loot;
            }
        }

        return null;
    }

    /*
     * HashMap Search
     * Searches for loot using its name as a key.
     * Average Time Complexity: O(1)
     */
    public Loot hashSearch(String name) {

        return lootMap.get(name.trim().toLowerCase());
    }

    /*
     * Algorithm: Inventory Statistics
     * Calculates the total quantity and value of all loot.
     * Time Complexity: O(n)
     */
    public void displayStatistics() {

        int totalQuantity = 0;
        double totalValue = 0;

        for (Loot loot : items) {

            totalQuantity += loot.getQuantity();

            totalValue += loot.getQuantity() * loot.getValue();
        }

        System.out.println("\n===== INVENTORY STATISTICS =====");
        System.out.println("Different Loot Entries: " + items.size());
        System.out.println("Total Item Quantity: " + totalQuantity);
        System.out.println("Total Inventory Value: " + totalValue);
    }

    /*
     * Algorithm: Merge Sort
     * Sorts loot items alphabetically by name.
     * Time Complexity: O(n log n)
     */
    public void mergeSort() {

        if (items.size() > 1) {
            mergeSortHelper(0, items.size() - 1);
        }
    }

    // Recursive method for merge sort
    private void mergeSortHelper(int left, int right) {

        if (left < right) {

            int middle = (left + right) / 2;

            mergeSortHelper(left, middle);
            mergeSortHelper(middle + 1, right);

            merge(left, middle, right);
        }
    }

    // Combines two sorted sections
    private void merge(int left, int middle, int right) {

        ArrayList<Loot> temp = new ArrayList<Loot>();

        int i = left;
        int j = middle + 1;

        while (i <= middle && j <= right) {

            if (items.get(i).getName().compareToIgnoreCase(
                    items.get(j).getName()) <= 0) {

                temp.add(items.get(i));
                i++;

            } else {

                temp.add(items.get(j));
                j++;
            }
        }

        // Add remaining items from the left section
        while (i <= middle) {
            temp.add(items.get(i));
            i++;
        }

        // Add remaining items from the right section
        while (j <= right) {
            temp.add(items.get(j));
            j++;
        }

        // Copy sorted items back into the inventory
        for (int k = 0; k < temp.size(); k++) {
            items.set(left + k, temp.get(k));
        }
    }
}