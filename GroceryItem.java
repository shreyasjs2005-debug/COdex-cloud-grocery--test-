public class GroceryItem {
    private static final String YELLOW_BACKGROUND = "\u001B[43m";
    private static final String BLACK_TEXT = "\u001B[30m";
    private static final String BOLD = "\u001B[1m";
    private static final String RESET = "\u001B[0m";

    private String itemName;
    private int quantity;
    private double purchasePrice;
    private String purchaseDate;
    private String sellingDate;
    private double sellingPrice;
    private int discountPercentage;
    private double profit;

    public GroceryItem(String itemName, int quantity, double purchasePrice, String purchaseDate,
                       String sellingDate, double sellingPrice, int discountPercentage, double profit) {
        this.itemName = itemName;
        this.quantity = quantity;
        this.purchasePrice = purchasePrice;
        this.purchaseDate = purchaseDate;
        this.sellingDate = sellingDate;
        this.sellingPrice = sellingPrice;
        this.discountPercentage = discountPercentage;
        this.profit = profit;
    }

    public String getItemName() {
        return itemName;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPurchasePrice() {
        return purchasePrice;
    }

    public String getPurchaseDate() {
        return purchaseDate;
    }

    public String getSellingDate() {
        return sellingDate;
    }

    public double getSellingPrice() {
        return sellingPrice;
    }

    public int getDiscountPercentage() {
        return discountPercentage;
    }

    public double getProfit() {
        return profit;
    }

    public static void displayTableHeader() {
        System.out.printf("%-22s %-6s %-16s %-15s %-15s %-14s %-10s %-12s\n",
                "Item Name", "Qty", "Purchase Price", "Purchase Date", "Selling Date", "Selling Price", "Discount", "Profit");
        System.out.println("----------------------------------------------------------------------------------------------------------------");
    }

    public void displayItem() {
        System.out.printf("%-22s %-6d %-16.2f %-15s %-15s %-14.2f %-10d %-12.2f\n",
                itemName, quantity, purchasePrice, purchaseDate, sellingDate, sellingPrice, discountPercentage, profit);
    }

    public void displayHighlightedItem() {
        displayTableHeader();
        System.out.print(YELLOW_BACKGROUND + BLACK_TEXT + BOLD);
        displayItem();
        System.out.print(RESET);
        System.out.println("----------------------------------------------------------------------------------------------------------------");
        System.out.println("Item Name      : " + itemName);
        System.out.println("Quantity       : " + quantity);
        System.out.println("Purchase Price : " + String.format("%.2f", purchasePrice));
        System.out.println("Purchase Date  : " + purchaseDate);
        System.out.println("Selling Date   : " + sellingDate);
        System.out.println("Selling Price  : " + String.format("%.2f", sellingPrice));
        System.out.println("Discount       : " + discountPercentage + "%");
        System.out.println("Profit         : " + String.format("%.2f", profit));
        System.out.println("----------------------------------------------------------------------------------------------------------------");
    }
}
    