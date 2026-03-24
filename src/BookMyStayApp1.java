/**
 * BookMyStayApp1
 *
 * Demonstrates booking request intake using a FIFO queue for fairness.
 * Requests are stored in arrival order for later processing.
 *
 * @author Sabariraja
 * @version 5.0
 */

import java.util.LinkedList;
import java.util.Queue;

// Reservation represents a guest booking request
class Reservation {
    private final String guestName;
    private final String roomType;
    private final int nights;

    public Reservation(String guestName, String roomType, int nights) {
        this.guestName = guestName;
        this.roomType = roomType;
        this.nights = nights;
    }

    public String getGuestName() { return guestName; }
    public String getRoomType() { return roomType; }
    public int getNights() { return nights; }

    @Override
    public String toString() {
        return "Reservation{" +
                "Guest='" + guestName + '\'' +
                ", Room='" + roomType + '\'' +
                ", Nights=" + nights +
                '}';
    }
}

// BookingRequestQueue manages incoming reservation requests
class BookingRequestQueue {
    private final Queue<Reservation> queue = new LinkedList<>();

    // Add a new reservation request
    public void addRequest(Reservation reservation) {
        queue.offer(reservation); // FIFO
        System.out.println("Added booking request: " + reservation.getGuestName());
    }

    // Peek at the next request without removing
    public Reservation peekNextRequest() {
        return queue.peek();
    }

    // Process and remove the next request from the queue
    public Reservation processNextRequest() {
        return queue.poll();
    }

    // Check if queue is empty
    public boolean isEmpty() {
        return queue.isEmpty();
    }

    // Display all requests in order
    public void displayAllRequests() {
        System.out.println("\nCurrent Booking Requests in Queue:");
        for (Reservation res : queue) {
            System.out.println(res);
        }
    }
}

public class BookMyStayApp1 {
    public static void main(String[] args) {
        // Initialize booking request queue
        BookingRequestQueue bookingQueue = new BookingRequestQueue();

        // Guests submit booking requests
        bookingQueue.addRequest(new Reservation("Alice", "Single Room", 2));
        bookingQueue.addRequest(new Reservation("Bob", "Double Room", 3));
        bookingQueue.addRequest(new Reservation("Charlie", "Suite Room", 1));

        // Display queued requests in order
        bookingQueue.displayAllRequests();

        // Simulate processing requests one by one (for demonstration)
        System.out.println("\nProcessing requests (FIFO order):");
        while (!bookingQueue.isEmpty()) {
            Reservation next = bookingQueue.processNextRequest();
            System.out.println("Processing: " + next);
        }

        System.out.println("\nAll booking requests processed (queue empty).");
    }
}