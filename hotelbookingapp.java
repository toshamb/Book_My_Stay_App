import java.util.*;

class Reservation {
    private String guestName;
    private String roomType;
    private String roomId;
    private boolean active;

    public Reservation(String guestName, String roomType, String roomId) {
        this.guestName = guestName;
        this.roomType = roomType;
        this.roomId = roomId;
        this.active = true;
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

    public boolean isActive() {
        return active;
    }

    public void cancel() {
        this.active = false;
    }

    public void displayReservation() {
        System.out.println("Reservation: Guest " + guestName +
                " | Room Type: " + roomType +
                " | Room ID: " + roomId +
                " | Status: " + (active ? "Active" : "Cancelled"));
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

    public void incrementAvailability(String type) {
        inventory.put(type, getAvailability(type) + 1);
    }

    public void displayInventory() {
        System.out.println("\nCurrent Inventory:");
        for (String type : inventory.keySet()) {
            System.out.println(type + " - Availability: " + inventory.get(type));
        }
    }
}

class CancellationService {
    private RoomInventory inventory;
    private Stack<String> rollbackStack;

    public CancellationService(RoomInventory inventory) {
        this.inventory = inventory;
        rollbackStack = new Stack<>();
    }

    public void cancelReservation(Reservation reservation) {
        if (reservation == null || !reservation.isActive()) {
            System.out.println("Cancellation Failed: Reservation invalid or already cancelled.");
            return;
        }
        reservation.cancel();
        rollbackStack.push(reservation.getRoomId());
        inventory.incrementAvailability(reservation.getRoomType());
        System.out.println("Cancellation Successful: Guest " + reservation.getGuestName() +
                " | Room ID: " + reservation.getRoomId() + " released.");
    }

    public void displayRollbackStack() {
        System.out.println("\nRollback Stack (Recently Released Rooms): " + rollbackStack);
    }
}

public class hotelbookingapp {
    public static void main(String[] args) {
        System.out.println("=======================================");
        System.out.println(" Welcome to Book My Stay App ");
        System.out.println(" Hotel Booking System v10.1 ");
        System.out.println("=======================================");

        RoomInventory inventory = new RoomInventory();
        inventory.addRoomType("Single Room", 0);
        inventory.addRoomType("Suite Room", 0);

        Reservation r1 = new Reservation("Alice", "Single Room", "SIN-001");
        Reservation r2 = new Reservation("Bob", "Suite Room", "SUI-002");

        r1.displayReservation();
        r2.displayReservation();

        CancellationService cancellationService = new CancellationService(inventory);

        cancellationService.cancelReservation(r1);
        cancellationService.cancelReservation(r2);
        cancellationService.cancelReservation(r2); // duplicate cancellation attempt

        r1.displayReservation();
        r2.displayReservation();

        inventory.displayInventory();
        cancellationService.displayRollbackStack();

        System.out.println("Application terminated successfully!");
    }
}