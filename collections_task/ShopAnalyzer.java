package collections_task;

import java.util.*;

public class ShopAnalyzer {
    public static void main(String[] args) {

        List<String> orders = new ArrayList<>();
        orders.add("Laptop");
        orders.add("Mouse");
        orders.add("Keyboard");
        orders.add("Laptop");
        orders.add("Phone");
        orders.add("Mouse");
        orders.add("Headphones");

        System.out.println("--- Original Orders ---");
        printCollection(orders);

        Set<String> uniqueOrders = new HashSet<>(orders);
        System.out.println("\n--- Unique Items (HashSet) ---");
        printCollection(uniqueOrders);

        Set<String> sortedOrders = new TreeSet<>(orders);
        System.out.println("\n--- Sorted Items (TreeSet) ---");
        printCollection(sortedOrders);

        Map<String, Integer> warehouse = new HashMap<>();
        warehouse.put("Laptop", 50);
        warehouse.put("Mouse", 120);
        warehouse.put("Keyboard", 30);
        warehouse.put("Phone", 25);
        warehouse.put("Headphones", 15);

        System.out.println("\n--- Warehouse Check ---");
        String targetItem = "Phone";
        System.out.println("Checking stock for " + targetItem + "...");

        if (warehouse.containsKey(targetItem)) {
            System.out.println("Quantity: " + warehouse.get(targetItem) + " items available.");
        } else {
            System.out.println("Товар не знайдено.");
        }
    }

    public static <T> void printCollection(Collection<T> collection) {
        System.out.println(collection);
    }
}