import java.util.ArrayList;
import java.util.LinkedList;

public class GroceryManager {
    private ArrayList<GroceryItem> arrayListItems;
    private LinkedList<GroceryItem> linkedListItems;
    private LinkedList<String> searchHistory;

    public GroceryManager() {
        arrayListItems = new ArrayList<GroceryItem>();
        linkedListItems = new LinkedList<GroceryItem>();
        searchHistory = new LinkedList<String>();
    }

    public void addItem(GroceryItem item) {
        arrayListItems.add(item);
        linkedListItems.add(item);
    }

    public void addSearchHistory(String searchName) {
        searchHistory.add(searchName);
    }

    public ArrayList<GroceryItem> searchArrayList(String searchName) {
        ArrayList<GroceryItem> results = new ArrayList<GroceryItem>();

        for (GroceryItem item : arrayListItems) {
            if (item.getItemName().toLowerCase().contains(searchName.toLowerCase())) {
                results.add(item);
            }
        }

        return results;
    }

    public ArrayList<GroceryItem> searchLinkedList(String searchName) {
        ArrayList<GroceryItem> results = new ArrayList<GroceryItem>();

        for (GroceryItem item : linkedListItems) {
            if (item.getItemName().toLowerCase().contains(searchName.toLowerCase())) {
                results.add(item);
            }
        }

        return results;
    }

    public void displayAllItems() {
        if (arrayListItems.isEmpty()) {
            System.out.println("No grocery items available.");
            return;
        }

        System.out.println("\nAll Grocery Items from Excel-style List:");
        GroceryItem.displayTableHeader();

        for (GroceryItem item : arrayListItems) {
            item.displayItem();
        }
    }

    public void displayLastSearch() {
        if (searchHistory.isEmpty()) {
            System.out.println("No search history yet.");
        } else {
            System.out.println("Last searched item: " + searchHistory.getLast());
        }
    }

    public void runRuntimeMeasurement() {
        int[] sizes = {30, 300, 3000, 30000};
        String searchName = "rice";

        System.out.println("\n========== RUNTIME MEASUREMENT ==========");
        System.out.println("Operation tested: Search item by name");
        System.out.println("Search keyword  : " + searchName);
        System.out.println();
        System.out.printf("%-12s %-22s %-22s\n", "Input Size", "ArrayList Runtime", "LinkedList Runtime");
        System.out.println("----------------------------------------------------------");

        for (int size : sizes) {
            ArrayList<GroceryItem> arrayData = makeArrayList(size);
            LinkedList<GroceryItem> linkedData = makeLinkedList(size);

            long arrayStart = System.nanoTime();
            searchArrayData(arrayData, searchName);
            long arrayEnd = System.nanoTime();

            long linkedStart = System.nanoTime();
            searchLinkedData(linkedData, searchName);
            long linkedEnd = System.nanoTime();

            long arrayRuntime = arrayEnd - arrayStart;
            long linkedRuntime = linkedEnd - linkedStart;

            System.out.printf("%-12d %-22d %-22d\n", size, arrayRuntime, linkedRuntime);
        }

        System.out.println("\nNote: Runtime is measured in nanoseconds.");
        System.out.println("ArrayList is a good primary choice here because this program mostly stores, displays, and searches rows.");
        System.out.println("LinkedList is included as the second data structure for comparison.");
    }

    private ArrayList<GroceryItem> makeArrayList(int size) {
        ArrayList<GroceryItem> newList = new ArrayList<GroceryItem>();

        for (int i = 0; i < size; i++) {
            GroceryItem item = arrayListItems.get(i % arrayListItems.size());
            newList.add(item);
        }

        return newList;
    }

    private LinkedList<GroceryItem> makeLinkedList(int size) {
        LinkedList<GroceryItem> newList = new LinkedList<GroceryItem>();

        for (int i = 0; i < size; i++) {
            GroceryItem item = arrayListItems.get(i % arrayListItems.size());
            newList.add(item);
        }

        return newList;
    }

    private ArrayList<GroceryItem> searchArrayData(ArrayList<GroceryItem> items, String searchName) {
        ArrayList<GroceryItem> results = new ArrayList<GroceryItem>();

        for (GroceryItem item : items) {
            if (item.getItemName().toLowerCase().contains(searchName.toLowerCase())) {
                results.add(item);
            }
        }

        return results;
    }

    private ArrayList<GroceryItem> searchLinkedData(LinkedList<GroceryItem> items, String searchName) {
        ArrayList<GroceryItem> results = new ArrayList<GroceryItem>();

        for (GroceryItem item : items) {
            if (item.getItemName().toLowerCase().contains(searchName.toLowerCase())) {
                results.add(item);
            }
        }

        return results;
    }
}
