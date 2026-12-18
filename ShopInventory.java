import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class ShopInventory {
    // Fictional stock records: {name, category, quantity}
    private static final String[][] DATA = {
        {"Notebook", "Stationery", "25"},
        {"Pen Pack", "Stationery", "8"},
        {"Stapler", "Stationery", "14"},
        {"USB Cable", "Electronics", "6"},
        {"Earphones", "Electronics", "18"},
        {"Power Bank", "Electronics", "4"},
        {"Rice 5kg", "Grocery", "40"},
        {"Cooking Oil", "Grocery", "9"},
        {"Tea Leaves", "Grocery", "22"},
        {"Water Bottle", "Household", "30"},
        {"Broom", "Household", "10"}
    };

    private static final int RESTOCK_LIMIT = 10;

    public static void main(String[] args) {
        // 1. Turn each DATA row into an Item and store it in an ArrayList
        ArrayList<Item> items = new ArrayList<>();
        for (String[] row : DATA) {
            items.add(new Item(row[0], row[1], Integer.parseInt(row[2])));
        }

        System.out.println("=== Inventory List ===");
        int number = 1;
        for (Item item : items) {
            System.out.println(number + ". " + item);
            number++;
        }

        // 2. HashMap: category -> running total quantity
        HashMap<String, Integer> totals = new HashMap<>();
        for (Item item : items) {
            totals.put(item.getCategory(),
                    totals.getOrDefault(item.getCategory(), 0) + item.getQuantity());
        }

        // 3. TreeMap keeps categories in alphabetical order
        TreeMap<String, Integer> sortedTotals = new TreeMap<>(totals);
        System.out.println();
        System.out.println("=== Category Totals (A-Z) ===");
        for (Map.Entry<String, Integer> entry : sortedTotals.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        // 4. Restock alerts for items with fewer than 10 units
        System.out.println();
        System.out.println("=== Restock Alerts ===");
        boolean anyRestock = false;
        for (Item item : items) {
            if (item.getQuantity() < RESTOCK_LIMIT) {
                System.out.println("RESTOCK: " + item.getName() + " (" + item.getCategory()
                        + ") has only " + item.getQuantity() + " units left");
                anyRestock = true;
            }
        }
        if (!anyRestock) {
            System.out.println("No items need restocking.");
        }
    }
}
