/**
 * BookMyStayApp1
 *
 * Demonstrates room search and availability check with centralized inventory,
 * providing read-only access to room availability and details.
 *
 * @author Sabariraja
 * @version 4.0
 */

import java.util.HashMap;
import java.util.Map;

abstract class Room {
    private final int numberOfBeds;
    private final double size;
    private final double price;

    public Room(int numberOfBeds, double size, double price) {
        this.numberOfBeds = numberOfBeds;
        this.size = size;
        this.price = price;
    }

    public int getNumberOfBeds() { return numberOfBeds; }
    public double getSize() { return size; }
    public double getPrice() { return price; }

    public abstract String getRoomType();

    public void displayDetails() {
        System.out.println(getRoomType() + ":");
        System.out.println("  Beds: " + numberOfBeds);
        System.out.println("  Size: " + size + " sq.m");
        System.out.println("  Price per night: $" + price);
    }
}

class SingleRoom extends Room {
    public SingleRoom() { super(1, 15.0, 50.0); }
    @Override public String getRoomType() { return "Single Room"; }
}

class DoubleRoom extends Room {
    public DoubleRoom() { super(2, 25.0, 90.0); }
    @Override public String getRoomType() { return "Double Room"; }
}

class SuiteRoom extends Room {
    public SuiteRoom() { super(3, 45.0, 150.0); }
    @Override public String getRoomType() { return "Suite Room"; }
}

// Centralized Inventory Manager - manages room availability (read-only for this use case)
class InventoryManager {

    private final Map<String, Integer> inventory = new HashMap<>();

    public InventoryManager() {
        inventory.put("Single Room", 10);
        inventory.put("Double Room", 5);
        inventory.put("Suite Room", 2);
    }

    public int getAvailability(String roomType) {
        return inventory.getOrDefault(roomType, 0);
    }
}

// Search service providing read-only search functionality
class RoomSearchService {

    private final InventoryManager inventoryManager;
    private final Map<String, Room> rooms = new HashMap<>();

    public RoomSearchService(InventoryManager inventoryManager) {
        this.inventoryManager = inventoryManager;

        rooms.put("Single Room", new SingleRoom());
        rooms.put("Double Room", new DoubleRoom());
        rooms.put("Suite Room", new SuiteRoom());
    }

    public void searchAndDisplayAvailableRooms() {
        System.out.println("Available Rooms:");

        boolean foundAvailable = false;

        for (Map.Entry<String, Room> entry : rooms.entrySet()) {
            String roomType = entry.getKey();
            int availability = inventoryManager.getAvailability(roomType);

            if (availability > 0) {
                entry.getValue().displayDetails();
                System.out.println("  Available: " + availability + "\n");
                foundAvailable = true;
            }
        }

        if (!foundAvailable) {
            System.out.println("No rooms available at this time.");
        }
    }
}

public class BookMyStayApp1 {
    public static void main(String[] args) {
        InventoryManager inventoryManager = new InventoryManager();
        RoomSearchService searchService = new RoomSearchService(inventoryManager);

        // Guest initiates room search
        searchService.searchAndDisplayAvailableRooms();

        // No state mutation during search
    }
}
