import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        GroceryManager groceryManager = new GroceryManager();

        loadItems(groceryManager);

        System.out.println("==========================================");
        System.out.println("        GROCERY ITEM SEARCH SYSTEM        ");
        System.out.println("==========================================");
        System.out.println("Primary Data Structure    : ArrayList");
        System.out.println("Alternative Data Structure: LinkedList");
        System.out.println("Data Source               : Excel-style grocery list");

        int choice = 0;

        while (choice != 6) {
            System.out.println("\n========== MENU ==========");
            System.out.println("1. Search item using ArrayList");
            System.out.println("2. Search item using LinkedList");
            System.out.println("3. Display all grocery items");
            System.out.println("4. Show last searched item");
            System.out.println("5. Runtime measurement");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            if (!input.hasNextInt()) {
                System.out.println("Invalid choice. Please enter a number.");
                input.nextLine();
                continue;
            }

            choice = input.nextInt();
            input.nextLine();

            if (choice == 1) {
                System.out.print("Enter item name to search: ");
                String searchName = input.nextLine();

                groceryManager.addSearchHistory(searchName);
                ArrayList<GroceryItem> results = groceryManager.searchArrayList(searchName);
                showResults(results, searchName, "ArrayList");

            } else if (choice == 2) {
                System.out.print("Enter item name to search: ");
                String searchName = input.nextLine();

                groceryManager.addSearchHistory(searchName);
                ArrayList<GroceryItem> results = groceryManager.searchLinkedList(searchName);
                showResults(results, searchName, "LinkedList");

            } else if (choice == 3) {
                groceryManager.displayAllItems();

            } else if (choice == 4) {
                groceryManager.displayLastSearch();

            } else if (choice == 5) {
                groceryManager.runRuntimeMeasurement();

            } else if (choice == 6) {
                System.out.println("Thank you for using the Grocery Item Search System.");

            } else {
                System.out.println("Invalid choice. Please try again.");
            }
        }

        input.close();
    }

    public static void showResults(ArrayList<GroceryItem> results, String searchName, String structureName) {
        System.out.println("\nSearching for \"" + searchName + "\" using " + structureName + "...");

        if (results.isEmpty()) {
            System.out.println("No item found with name containing: " + searchName);
        } else {
            System.out.println("\n********** SEARCH RESULT FOUND **********");
            System.out.println("The matching Excel-list row is highlighted below:");

            for (GroceryItem item : results) {
                item.displayHighlightedItem();
            }
        }
    }

    public static void loadItems(GroceryManager groceryManager) {
        groceryManager.addItem(new GroceryItem("Rice", 40, 850000, "02-Apr-2026", "10-Apr-2026", 977500, 12, 255000.00));
        groceryManager.addItem(new GroceryItem("Salt", 15, 25000, "02-Apr-2026", "18-Apr-2026", 28750, 4, 6666.67));
        groceryManager.addItem(new GroceryItem("Toothpaste", 20, 32000, "02-Apr-2026", "14-Apr-2026", 36800, 6, 9600.00));
        groceryManager.addItem(new GroceryItem("Chocolate", 25, 45000, "02-Apr-2026", "13-Apr-2026", 51750, 8, 14400.00));
        groceryManager.addItem(new GroceryItem("Cool Drinks", 36, 12000, "02-Apr-2026", "12-Apr-2026", 13800, 11, 3666.67));
        groceryManager.addItem(new GroceryItem("Carrot", 18, 22000, "02-Apr-2026", "20-Apr-2026", 25300, 5, 6111.11));
        groceryManager.addItem(new GroceryItem("Cucumber", 16, 18000, "02-Apr-2026", "20-Apr-2026", 20700, 5, 5625.00));
        groceryManager.addItem(new GroceryItem("Tomato", 22, 24000, "02-Apr-2026", "20-Apr-2026", 27600, 7, 7636.36));
        groceryManager.addItem(new GroceryItem("Beans", 20, 26000, "02-Apr-2026", "20-Apr-2026", 29900, 6, 7800.00));
        groceryManager.addItem(new GroceryItem("Peas", 15, 30000, "02-Apr-2026", "03-Apr-2026", 34500, 4, 8000.00));
        groceryManager.addItem(new GroceryItem("Potato Chips", 30, 28000, "02-Apr-2026", "13-Apr-2026", 32200, 9, 8400.00));
        groceryManager.addItem(new GroceryItem("Instant Noodles", 50, 4500, "02-Apr-2026", "18-Apr-2026", 5175, 15, 1350.00));
        groceryManager.addItem(new GroceryItem("Laundry Detergent", 12, 78000, "02-Apr-2026", "07-Apr-2026", 89700, 4, 26000.00));
        groceryManager.addItem(new GroceryItem("Fabric Softener", 10, 55000, "02-Apr-2026", "07-Apr-2026", 63250, 3, 16500.00));
        groceryManager.addItem(new GroceryItem("Dishwashing Liquid", 14, 40000, "02-Apr-2026", "04-Apr-2026", 46000, 4, 11428.57));
        groceryManager.addItem(new GroceryItem("Notebook", 25, 18000, "02-Apr-2026", "19-Apr-2026", 20700, 8, 5760.00));
        groceryManager.addItem(new GroceryItem("Pens", 40, 6000, "02-Apr-2026", "19-Apr-2026", 6900, 12, 1800.00));
        groceryManager.addItem(new GroceryItem("Pencils", 35, 4000, "02-Apr-2026", "19-Apr-2026", 4600, 10, 1142.86));
        groceryManager.addItem(new GroceryItem("Erasers", 30, 3000, "02-Apr-2026", "19-Apr-2026", 3450, 9, 900.00));
        groceryManager.addItem(new GroceryItem("Markers", 18, 15000, "02-Apr-2026", "03-Apr-2026", 17250, 5, 4166.67));
        groceryManager.addItem(new GroceryItem("Apples", 20, 38000, "02-Apr-2026", "15-Apr-2026", 43700, 6, 11400.00));
        groceryManager.addItem(new GroceryItem("Bananas", 25, 24000, "02-Apr-2026", "06-Apr-2026", 27600, 8, 7680.00));
        groceryManager.addItem(new GroceryItem("Oranges", 18, 32000, "02-Apr-2026", "16-Apr-2026", 36800, 5, 8888.89));
        groceryManager.addItem(new GroceryItem("Milk", 24, 22000, "02-Apr-2026", "07-Apr-2026", 25300, 7, 6416.67));
        groceryManager.addItem(new GroceryItem("Bread", 20, 18000, "02-Apr-2026", "09-Apr-2026", 20700, 6, 5400.00));
        groceryManager.addItem(new GroceryItem("Cooking Oil", 16, 42000, "02-Apr-2026", "13-Apr-2026", 48300, 5, 13125.00));
        groceryManager.addItem(new GroceryItem("Sugar", 20, 21000, "02-Apr-2026", "09-Apr-2026", 24150, 6, 6300.00));
        groceryManager.addItem(new GroceryItem("Tea", 14, 26000, "02-Apr-2026", "10-Apr-2026", 29900, 4, 7428.57));
        groceryManager.addItem(new GroceryItem("Coffee", 18, 48000, "02-Apr-2026", "14-Apr-2026", 55200, 5, 13333.33));
        groceryManager.addItem(new GroceryItem("Biscuits", 28, 20000, "02-Apr-2026", "19-Apr-2026", 23000, 8, 5714.29));
    }
}
