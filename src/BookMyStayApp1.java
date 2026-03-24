/**
 * UseCase3InventorySetup
 *
 * Demonstrates centralized room inventory management using HashMap.
 * This version replaces scattered availability variables with a single source of truth.
 *
 * @author Sabariraja
 * @version 3.1
 */

import java.util.HashMap;
import java.util.Map;

public class BookMyStayApp1 {

    // Inventory map: room type -> available count
    private Map<String, Integer> inventory;

    // Constructor initializes inventory with room types and availability
    public BookMyStayApp1() {
        inventory = new HashMap<>();
        // Register room types with initial availability
        inventory.put("Single Room", 10);
        inventory.put("Double Room", 5);
        inventory.put("Suite Room", 2);
    }

    // Retrieve availability for a room type
    public int getAvailability(String roomType) {
        return inventory.getOrDefault(roomType, 0);
    }

    // Update availability for a room type (add or subtract)
    public void updateAvailability(String roomType, int change) {
        int current = inventory.getOrDefault(roomType, 0);
        int updated = current + change;
        if (updated < 0) {
            System.out.println("Cannot reduce availability below zero for " + roomType);
            return;
        }
        inventory.put(roomType, updated);
    }

    // Display current inventory state
    public void displayInventory() {
        System.out.println("Current Room Inventory:");
        for (Map.Entry<String, Integer> entry : inventory.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue() + " available");
        }
    }

    public static void main(String[] args) {
        // Initialize inventory manager
        BookMyStayApp1 inventoryManager = new BookMyStayApp1();

        // Display initial inventory
        inventoryManager.displayInventory();

        // Simulate some updates
        System.out.println("\nBooking 2 Single Rooms...");
        inventoryManager.updateAvailability("Single Room", -2);

        System.out.println("Adding 1 Suite Room...");
        inventoryManager.updateAvailability("Suite Room", 1);

        // Display updated inventory
        System.out.println();
        inventoryManager.displayInventory();
    }
}