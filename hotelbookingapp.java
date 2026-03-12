import java.util.*;

class Reservation {
    private String guestName;
    private String roomType;
    private String roomId;

    public Reservation(String guestName, String roomType, String roomId) {
        this.guestName = guestName;
        this.roomType = roomType;
        this.roomId = roomId;
    }

    public String getGuestName() {
        return guestName;
    }

    public String getRoomType() {
        return roomType;
    }

    public String getRoomId() {
        return roomId;
    }

    public void displayReservation() {
        System.out.println("Reservation Confirmed: Guest " + guestName +
                " | Room Type: " + roomType +
                " | Room ID: " + roomId);
    }
}

class RoomInventory {
    private Map<String, Integer> inventory;

    public RoomInventory() {
        inventory = new HashMap<>();
    }

    public synchronized void addRoomType(String type, int count) {
        inventory.put(type, count);
    }

    public synchronized int getAvailability(String type) {
        return inventory.getOrDefault(type, 0);
    }

    public synchronized boolean allocateRoom(String type) {
        int available = getAvailability(type);
        if (available > 0) {
            inventory.put(type, available - 1);
            return true;
        }
        return false;
    }

    public synchronized void displayInventory() {
        System.out.println("\nCurrent Inventory:");
        for (String type : inventory.keySet()) {
            System.out.println(type + " - Availability: " + inventory.get(type));
        }
    }
}

class BookingProcessor implements Runnable {
    private RoomInventory inventory;
    private String guestName;
    private String roomType;

    public BookingProcessor(RoomInventory inventory, String guestName, String roomType) {
        this.inventory = inventory;
        this.guestName = guestName;
        this.roomType = roomType;
    }

    @Override
    public void run() {
        synchronized (inventory) {
            if (inventory.allocateRoom(roomType)) {
                String roomId = roomType.substring(0, 3).toUpperCase() + "-" + UUID.randomUUID().toString().substring(0, 5);
                Reservation reservation = new Reservation(guestName, roomType, roomId);
                reservation.displayReservation();
            } else {
                System.out.println("Reservation Failed: No availability for " + roomType +
                        " (Guest: " + guestName + ")");
            }
        }
    }
}

public class hotelbookingapp {
    public static void main(String[] args) {
        System.out.println("=======================================");
        System.out.println(" Welcome to Book My Stay App ");
        System.out.println(" Hotel Booking System v11.1 ");
        System.out.println("=======================================");

        RoomInventory inventory = new RoomInventory();
        inventory.addRoomType("Single Room", 2);
        inventory.addRoomType("Suite Room", 1);

        Thread t1 = new Thread(new BookingProcessor(inventory, "Alice", "Single Room"));
        Thread t2 = new Thread(new BookingProcessor(inventory, "Bob", "Single Room"));
        Thread t3 = new Thread(new BookingProcessor(inventory, "Charlie", "Suite Room"));
        Thread t4 = new Thread(new BookingProcessor(inventory, "David", "Suite Room")); // should fail

        t1.start();
        t2.start();
        t3.start();
        t4.start();

        try {
            t1.join();
            t2.join();
            t3.join();
            t4.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        inventory.displayInventory();

        System.out.println("Application terminated successfully!");
    }
}