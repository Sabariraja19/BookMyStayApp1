abstract class Room {
    private final int numberOfBeds;
    private final double size;
    private final double price;

    public Room(int numberOfBeds, double size, double price) {
        this.numberOfBeds = numberOfBeds;
        this.size = size;
        this.price = price;
    }

    // getters if needed
    public int getNumberOfBeds() { return numberOfBeds; }
    public double getSize() { return size; }
    public double getPrice() { return price; }

    // ... rest unchanged
}

public class BookMyStayApp1 {

    static int singleRoomAvailability = 10;
    static int doubleRoomAvailability = 5;
    static int suiteRoomAvailability = 2;

    // You can keep or remove 'public' on main based on your Java version
    public static void main(String[] args) {

        // main code...
    }
}