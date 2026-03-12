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
        System.out.println("Reservation: Guest " + guestName +
                " | Room Type: " + roomType +
                " | Room ID: " + roomId);
    }
}

class Service {
    private String name;
    private double cost;

    public Service(String name, double cost) {
        this.name = name;
        this.cost = cost;
    }

    public String getName() {
        return name;
    }

    public double getCost() {
        return cost;
    }

    public void displayService() {
        System.out.println("Service: " + name + " | Cost: $" + cost);
    }
}

class AddOnServiceManager {
    private Map<String, List<Service>> reservationServices;

    public AddOnServiceManager() {
        reservationServices = new HashMap<>();
    }

    public void addServiceToReservation(Reservation reservation, Service service) {
        reservationServices
                .computeIfAbsent(reservation.getRoomId(), k -> new ArrayList<>())
                .add(service);
        System.out.println("Added service '" + service.getName() +
                "' to reservation for " + reservation.getGuestName());
    }

    public void displayServicesForReservation(Reservation reservation) {
        List<Service> services = reservationServices.getOrDefault(reservation.getRoomId(), new ArrayList<>());
        System.out.println("\nServices for Reservation ID " + reservation.getRoomId() + ":");
        double totalCost = 0;
        for (Service s : services) {
            s.displayService();
            totalCost += s.getCost();
        }
        System.out.println("Total Additional Cost: $" + totalCost);
    }
}

public class hotelbookingapp {
    public static void main(String[] args) {
        System.out.println("=======================================");
        System.out.println(" Welcome to Book My Stay App ");
        System.out.println(" Hotel Booking System v7.1 ");
        System.out.println("=======================================");

        Reservation r1 = new Reservation("Alice", "Single Room", "SIN-001");
        Reservation r2 = new Reservation("Bob", "Suite Room", "SUI-002");

        r1.displayReservation();
        r2.displayReservation();

        Service breakfast = new Service("Breakfast", 20.0);
        Service spa = new Service("Spa Access", 50.0);
        Service airportPickup = new Service("Airport Pickup", 30.0);

        AddOnServiceManager manager = new AddOnServiceManager();
        manager.addServiceToReservation(r1, breakfast);
        manager.addServiceToReservation(r1, airportPickup);
        manager.addServiceToReservation(r2, spa);

        manager.displayServicesForReservation(r1);
        manager.displayServicesForReservation(r2);

        System.out.println("Application terminated successfully!");
    }
}