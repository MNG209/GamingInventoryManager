# Gaming Inventory & Statistics Manager

## Overview

For my CPSC 39 final project, I decided to create a gaming inventory manager using Java. The idea was to make a simple program where you can keep track of items collected in different games, along with their quantities and values.

The program runs through a console menu and allows users to manage their inventory without having to manually keep track of everything.

## Features

- Add items with a name, category, quantity, and value.
- Remove items from the inventory.
- View all stored items.
- Search for items using two different search methods.
- Sort items alphabetically.
- View the total quantity and value of inventory items.
- Save and load inventory data using a CSV file.
- Keep track of items added and removed.
- Prevent duplicate item names and invalid inputs.

## Classes

The program is separated into five Java classes.

**Main.java:** Runs the main menu and handles user input.

**Loot.java:** Stores information about each item, including its name, category, quantity, and value.

**Inventory.java:** Handles adding, removing, and displaying items. It also keeps track of inventory history.

**InventoryManager.java:** Handles searching, sorting, and calculating inventory statistics.

**FileManager.java:** Handles saving and loading inventory data using a CSV file.

## Data Structures

I used three data structures for different parts of the program.

**ArrayList:** Stores the inventory items and allows items to be added or removed.

**HashMap:** Allows items to be searched by name without having to go through the entire inventory.

**LinkedList:** Keeps a history of items being added and removed.

## Algorithms

The program uses three main algorithms.

**Linear Search - O(n):** Goes through the inventory until it finds an item with a matching name.

**Merge Sort - O(n log n):** Uses recursion to divide the inventory into smaller sections before sorting everything alphabetically.

**Inventory Statistics - O(n):** Goes through the inventory to calculate the total quantity and value of all items.

I also included HashMap searching, which has an average lookup time of O(1).

## How to Run

1. Download the project from GitHub.
2. Open the project in Eclipse.
3. Make sure the Java files are in the `gaminginventory` package.
4. Run `Main.java`.
5. Use the console menu to add, remove, search, or manage items.

Option 9 saves inventory data to `src/Loot.csv`, and option 10 loads saved inventory data.

## Tools Used

- Java
- Eclipse IDE
- GitHub
- CSV files

## Author

Mark Gonzales  
CPSC 39

## Acknowledgments

ChatGPT and Gemini were used as references for debugging, understanding Java concepts, and assisting with parts of the code I had trouble implementing.
