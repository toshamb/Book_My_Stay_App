import java.util.*;

class InvalidBookingException extends Exception {
    public InvalidBookingException(String message) {
        super(message);
    }
}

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
        System.out.println("Reservation: Guest " + guestName +
                " | Room Type: " + roomType +
                " | Room ID: " + roomId);
    }
}

class RoomInventory {
    private Map<String, Integer> inventory;

    public RoomInventory() {
        inventory = new HashMap<>();
    }

    public void addRoomType(String type, int count) {
        inventory.put(type, count);
    }

    public int getAvailability(String type) {
        return inventory.getOrDefault(type, 0);
    }

    public void allocateRoom(String type) throws InvalidBookingException {
        if (!inventory.containsKey(type)) {
            throw new InvalidBookingException("Invalid room type: " + type);
        }
        int available = inventory.get(type);
        if (available <= 0) {
            throw new InvalidBookingException("No availability for room type: " + type);
        }
        inventory.put(type, available - 1);
    }

    public void displayInventory() {
        System.out.println("\nCurrent Inventory:");
        for (String type : inventory.keySet()) {
            System.out.println(type + " - Availability: " + inventory.get(type));
        }
    }
}

public class hotelbookingapp {
    public static void main(String[] args) {
        System.out.println("=======================================");
        System.out.println(" Welcome to Book My Stay App ");
        System.out.println(" Hotel Booking System v9.1 ");
        System.out.println("=======================================");

        RoomInventory inventory = new RoomInventory();
        inventory.addRoomType("Single Room", 1);
        inventory.addRoomType("Double Room", 0);

        try {
            inventory.allocateRoom("Single Room");
            Reservation r1 = new Reservation("Alice", "Single Room", "SIN-001");
            r1.displayReservation();
        } catch (InvalidBookingException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            inventory.allocateRoom("Double Room"); // should fail
            Reservation r2 = new Reservation("Bob", "Double Room", "DOU-002");
            r2.displayReservation();
        } catch (InvalidBookingException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            inventory.allocateRoom("Luxury Room"); // invalid type
            Reservation r3 = new Reservation("Charlie", "Luxury Room", "LUX-003");
            r3.displayReservation();
        } catch (InvalidBookingException e) {
            System.out.println("Error: " + e.getMessage());
        }

        inventory.displayInventory();

        System.out.println("Application terminated successfully!");
    }
}