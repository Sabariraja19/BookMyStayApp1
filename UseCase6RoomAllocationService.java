/**
 * ==========================================================
 * CLASS - RoomAllocationService
 * ==========================================================
 *
 * Use Case 6: Reservation Confirmation & Room Allocation
 *
 * Description:
 * This class is responsible for confirming booking requests
 * and assigning rooms.
 *
 * It ensures:
 * - Each room ID is unique
 * - Inventory is updated immediately
 * - No room is double-booked
 *
 * @version 6.0
 */

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

class Reservation {
    private final String guestName;
    private final String roomType;
    private final int nights;
    private String assignedRoomId;

    public Reservation(String guestName, String roomType, int nights) {
        this.guestName = guestName;
        this.roomType = roomType;
        this.nights = nights;
    }

    public String getGuestName() { return guestName; }
    public String getRoomType() { return roomType; }
    public int getNights() { return nights; }
    public String getAssignedRoomId() { return assignedRoomId; }

    public void setAssignedRoomId(String assignedRoomId) {
        this.assignedRoomId = assignedRoomId;
    }

    @Override
    public String toString() {
        return "Reservation{" +
                "Guest='" + guestName + '\'' +
                ", Room='" + roomType + '\'' +
                ", Nights=" + nights +
                ", RoomId='" + assignedRoomId + '\'' +
                '}';
    }
}

class BookingRequestQueue {
    private final Queue<Reservation> queue = new LinkedList<>();

    public void addRequest(Reservation reservation) {
        queue.offer(reservation);
        System.out.println("Added booking request: " + reservation.getGuestName());
    }

    public Reservation processNextRequest() {
        return queue.poll();
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }
}

class RoomInventory {
    private final Map<String, Integer> availableByType = new HashMap<>();

    public void addRoomType(String roomType, int count) {
        availableByType.put(roomType, count);
    }

    public boolean isAvailable(String roomType) {
        return availableByType.getOrDefault(roomType, 0) > 0;
    }

    public void decrement(String roomType) {
        int count = availableByType.getOrDefault(roomType, 0);
        if (count <= 0) {
            throw new IllegalStateException("No rooms available for: " + roomType);
        }
        availableByType.put(roomType, count - 1);
    }

    public int getAvailable(String roomType) {
        return availableByType.getOrDefault(roomType, 0);
    }

    public void displayAvailability() {
        System.out.println("\nCurrent Inventory:");
        for (Map.Entry<String, Integer> entry : availableByType.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}

class RoomAllocationService {
    /**
     * Stores all allocated room IDs to
     * prevent duplicate assignments.
     */
    private final Set<String> allocatedRoomIds;

    /**
     * Stores assigned room IDs by room type.
     * Key   -> Room type
     * Value -> Set of assigned room IDs
     */
    private final Map<String, Set<String>> assignedRoomsByType;

    /**
     * Initializes allocation tracking structures.
     */
    public RoomAllocationService() {
        this.allocatedRoomIds = new HashSet<>();
        this.assignedRoomsByType = new HashMap<>();
    }

    /**
     * Confirms a booking request by assigning
     * a unique room ID and updating inventory.
     *
     * @param reservation booking request
     * @param inventory centralized room inventory
     */
    public void allocateRoom(Reservation reservation, RoomInventory inventory) {
        if (reservation == null) {
            return;
        }

        String roomType = reservation.getRoomType();
        if (!inventory.isAvailable(roomType)) {
            System.out.println("No availability for " + roomType + " (request by " +
                    reservation.getGuestName() + ")");
            return;
        }

        String roomId = generateRoomId(roomType);
        allocatedRoomIds.add(roomId);
        assignedRoomsByType
                .computeIfAbsent(roomType, k -> new HashSet<>())
                .add(roomId);

        inventory.decrement(roomType);
        reservation.setAssignedRoomId(roomId);

        System.out.println("Confirmed: " + reservation);
    }

    /**
     * Generates a unique room ID
     * for the given room type.
     *
     * @param roomType type of room
     * @return unique room ID
     */
    private String generateRoomId(String roomType) {
        String base = roomType.toUpperCase().replace(" ", "");
        int counter = 1;
        String candidate;
        do {
            candidate = base + "-" + counter;
            counter++;
        } while (allocatedRoomIds.contains(candidate));
        return candidate;
    }

    public void displayAssignedRooms() {
        System.out.println("\nAssigned Rooms by Type:");
        for (Map.Entry<String, Set<String>> entry : assignedRoomsByType.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}

public class UseCase6RoomAllocationService {
    public static void main(String[] args) {
        BookingRequestQueue bookingQueue = new BookingRequestQueue();
        RoomInventory inventory = new RoomInventory();
        RoomAllocationService allocationService = new RoomAllocationService();

        inventory.addRoomType("Single Room", 1);
        inventory.addRoomType("Double Room", 2);
        inventory.addRoomType("Suite Room", 1);

        bookingQueue.addRequest(new Reservation("Alice", "Single Room", 2));
        bookingQueue.addRequest(new Reservation("Bob", "Double Room", 3));
        bookingQueue.addRequest(new Reservation("Charlie", "Suite Room", 1));
        bookingQueue.addRequest(new Reservation("Diana", "Single Room", 1));

        System.out.println("\nProcessing requests (FIFO order):");
        while (!bookingQueue.isEmpty()) {
            Reservation next = bookingQueue.processNextRequest();
            allocationService.allocateRoom(next, inventory);
        }

        allocationService.displayAssignedRooms();
        inventory.displayAvailability();
    }
}
