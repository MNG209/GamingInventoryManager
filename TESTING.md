# Gaming Inventory Manager - Testing

## Overview

This file covers the main features I tested while working on my Gaming Inventory & Statistics Manager project.

## Adding and Removing Items

I tested adding and removing items using the main menu. Items should appear in the inventory after being added and disappear when removed.

The program also checks for duplicate item names and invalid quantities or values.

## Searching

I tested both linear search and HashMap search using items already stored in the inventory.

Both searches correctly found the items when I entered their names. The searches also ignore capitalization.

## Sorting

Merge sort arranges the inventory alphabetically by item name. This can be checked by adding several items in a random order and selecting the sorting option.

## Inventory Statistics

The statistics feature calculates the total number of different items, their combined quantity, and their total value.

For example, an item worth 100 with a quantity of 5 should contribute 500 to the total inventory value.

## Saving and Loading

I tested saving and loading inventory data using a CSV file.

The program saves item information to `src/Loot.csv` and loads the saved items back into the inventory.

## Inventory History

The LinkedList records when items are added or removed. The history can be viewed using option 11.

## Conclusion

These tests helped me check that the main features of the program were working correctly and that the different classes were communicating properly.
