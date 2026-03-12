import java.util.HashMap;

abstract class Room {
    private String type;
    private int beds;
    private double price;

    public Room(String type, int beds, double price) {
        this.type = type;
        this.beds = beds;
        this.price = price;
    }

    public String getType() {
        return type;
    }

    public int getBeds() {
        return beds;
    }

    public double getPrice() {
        return price;
    }

    public void displayDetails() {
        System.out.println("Room Type: " + type);
        System.out.println("Beds: " + beds);
        System.out.println("Price per night: $" + price);
    }
}

class SingleRoom extends Room {
    public SingleRoom() {
        super("Single Room", 1, 50.0);
    }
}

class DoubleRoom extends Room {
    public DoubleRoom() {
        super("Double Room", 2, 90.0);
    }
}

class SuiteRoom extends Room {
    public SuiteRoom() {
        super("Suite Room", 3, 200.0);
    }
}

class RoomInventory {
    private HashMap<String, Integer> inventory;

    public RoomInventory() {
        inventory = new HashMap<>();
    }

    public void addRoomType(String type, int count) {
        inventory.put(type, count);
    }

    public int getAvailability(String type) {
        return inventory.getOrDefault(type, 0);
    }

    public void updateAvailability(String type, int newCount) {
        if (inventory.containsKey(type)) {
            inventory.put(type, newCount);
        }
    }

    public HashMap<String, Integer> getInventorySnapshot() {
        return new HashMap<>(inventory);
    }
}

class SearchService {
    private RoomInventory inventory;

    public SearchService(RoomInventory inventory) {
        this.inventory = inventory;
    }

    public void displayAvailableRooms(Room[] rooms) {
        System.out.println("\nAvailable Rooms for Guests:");
        HashMap<String, Integer> snapshot = inventory.getInventorySnapshot();
        for (Room room : rooms) {
            int available = snapshot.getOrDefault(room.getType(), 0);
            if (available > 0) {
                room.displayDetails();
                System.out.println("Availability: " + available + "\n");
            }
        }
    }
}

public class hotelbookingapp {
    public static void main(String[] args) {
        System.out.println("=======================================");
        System.out.println(" Welcome to Book My Stay App ");
        System.out.println(" Hotel Booking System v4.1 ");
        System.out.println("=======================================");

        Room single = new SingleRoom();
        Room doubleRoom = new DoubleRoom();
        Room suite = new SuiteRoom();

        RoomInventory inventory = new RoomInventory();
        inventory.addRoomType(single.getType(), 5);
        inventory.addRoomType(doubleRoom.getType(), 0); // unavailable
        inventory.addRoomType(suite.getType(), 2);

        SearchService searchService = new SearchService(inventory);
        Room[] rooms = { single, doubleRoom, suite };

        searchService.displayAvailableRooms(rooms);

        System.out.println("Application terminated successfully!");
    }
}