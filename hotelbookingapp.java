import java.io.*;
import java.util.*;

class Reservation implements Serializable {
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

class RoomInventory implements Serializable {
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

    public void allocateRoom(String type) {
        int available = getAvailability(type);
        if (available > 0) {
            inventory.put(type, available - 1);
        }
    }

    public void displayInventory() {
        System.out.println("\nCurrent Inventory:");
        for (String type : inventory.keySet()) {
            System.out.println(type + " - Availability: " + inventory.get(type));
        }
    }
}

class BookingHistory implements Serializable {
    private List<Reservation> history;

    public BookingHistory() {
        history = new ArrayList<>();
    }

    public void addReservation(Reservation reservation) {
        history.add(reservation);
        System.out.println("Reservation stored for " + reservation.getGuestName());
    }

    public List<Reservation> getHistory() {
        return history;
    }

    public void displayHistory() {
        System.out.println("\n=== Booking History ===");
        for (Reservation r : history) {
            r.displayReservation();
        }
    }
}

class PersistenceService {
    public static void saveState(RoomInventory inventory, BookingHistory history, String filename) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(inventory);
            oos.writeObject(history);
            System.out.println("System state saved successfully.");
        } catch (IOException e) {
            System.out.println("Error saving state: " + e.getMessage());
        }
    }

    public static Object[] loadState(String filename) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            RoomInventory inventory = (RoomInventory) ois.readObject();
            BookingHistory history = (BookingHistory) ois.readObject();
            System.out.println("System state loaded successfully.");
            return new Object[]{inventory, history};
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading state: " + e.getMessage());
            return new Object[]{new RoomInventory(), new BookingHistory()};
        }
    }
}

public class hotelbookingapp {
    public static void main(String[] args) {
        System.out.println("=======================================");
        System.out.println(" Welcome to Book My Stay App ");
        System.out.println(" Hotel Booking System v12.1 ");
        System.out.println("=======================================");

        String filename = "system_state.dat";

        Object[] state = PersistenceService.loadState(filename);
        RoomInventory inventory = (RoomInventory) state[0];
        BookingHistory history = (BookingHistory) state[1];

        if (inventory.getAvailability("Single Room") == 0 && history.getHistory().isEmpty()) {
            inventory.addRoomType("Single Room", 2);
            inventory.addRoomType("Suite Room", 1);

            Reservation r1 = new Reservation("Alice", "Single Room", "SIN-001");
            Reservation r2 = new Reservation("Bob", "Suite Room", "SUI-002");

            inventory.allocateRoom("Single Room");
            inventory.allocateRoom("Suite Room");

            history.addReservation(r1);
            history.addReservation(r2);
        }

        inventory.displayInventory();
        history.displayHistory();

        PersistenceService.saveState(inventory, history, filename);

        System.out.println("Application terminated successfully!");
    }
}