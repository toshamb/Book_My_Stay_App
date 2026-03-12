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

class BookingHistory {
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
}

class BookingReportService {
    private BookingHistory history;

    public BookingReportService(BookingHistory history) {
        this.history = history;
    }

    public void generateReport() {
        System.out.println("\n=== Booking Report ===");
        List<Reservation> reservations = history.getHistory();
        if (reservations.isEmpty()) {
            System.out.println("No reservations found.");
            return;
        }
        for (Reservation r : reservations) {
            r.displayReservation();
        }
        System.out.println("Total Reservations: " + reservations.size());
    }
}

public class hotelbookingapp {
    public static void main(String[] args) {
        System.out.println("=======================================");
        System.out.println(" Welcome to Book My Stay App ");
        System.out.println(" Hotel Booking System v8.1 ");
        System.out.println("=======================================");

        BookingHistory bookingHistory = new BookingHistory();

        Reservation r1 = new Reservation("Alice", "Single Room", "SIN-001");
        Reservation r2 = new Reservation("Bob", "Suite Room", "SUI-002");
        Reservation r3 = new Reservation("Charlie", "Double Room", "DOU-003");

        bookingHistory.addReservation(r1);
        bookingHistory.addReservation(r2);
        bookingHistory.addReservation(r3);

        BookingReportService reportService = new BookingReportService(bookingHistory);
        reportService.generateReport();

        System.out.println("Application terminated successfully!");
    }
}