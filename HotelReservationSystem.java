import java.util.*;

class Room {
    int roomID;
    String type;
    double pricePerNight;

    Room(int roomID, String type, double pricePerNight) {
        this.roomID = roomID;
        this.type = type;
        this.pricePerNight = pricePerNight;
    }

    public String toString() {
        return String.format("%-10d %-10s %-10.2f", roomID, type, pricePerNight);
    }
}

class Guest {
    int guestID;
    String name;

    Guest(int guestID, String name) {
        this.guestID = guestID;
        this.name = name;
    }

    public String toString() {
        return String.format("%-10d %-10s", guestID, name);
    }
}

class Reservation implements Comparable<Reservation> {
    int reservationID;
    int guestID;
    int roomID;
    String checkInDate;
    String checkOutDate;
    int priority; // Higher = VIP

    Reservation(int reservationID, int guestID, int roomID, String checkInDate, String checkOutDate, int priority) {
        this.reservationID = reservationID;
        this.guestID = guestID;
        this.roomID = roomID;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.priority = priority;
    }

    public int compareTo(Reservation r) {
        return Integer.compare(r.priority, this.priority); // Higher priority served first
    }

    public String toString() {
        return String.format("%-10d %-10d %-10d %-12s %-12s %-10s",
                reservationID, guestID, roomID, checkInDate, checkOutDate,
                (priority == 2 ? "VIP" : "Regular"));
    }
}

public class HotelReservationSystem {
    static ArrayList<Room> rooms = new ArrayList<>();
    static ArrayList<Guest> guests = new ArrayList<>();
    static PriorityQueue<Reservation> reservations = new PriorityQueue<>();

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        // Initialize system with two rooms, two guests, two reservations
        rooms.add(new Room(101, "Single", 1200));
        rooms.add(new Room(102, "Deluxe", 2500));

        guests.add(new Guest(1, "Kaviya"));
        guests.add(new Guest(2, "Durga"));

        reservations.add(new Reservation(1, 1, 101, "2025-10-20", "2025-10-22", 2));
        reservations.add(new Reservation(2, 2, 102, "2025-10-21", "2025-10-23", 1));

        while (true) {
            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. Add Room");
            System.out.println("2. Add Guest");
            System.out.println("3. Add Reservation");
            System.out.println("4. Update Room");
            System.out.println("5. Update Guest");
            System.out.println("6. Update Reservation");
            System.out.println("7. Delete Room");
            System.out.println("8. Delete Guest");
            System.out.println("9. Delete Reservation");
            System.out.println("10. Display Rooms");
            System.out.println("11. Display Guests");
            System.out.println("12. Display Reservations");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1 -> addRoom();
                case 2 -> addGuest();
                case 3 -> addReservation();
                case 4 -> updateRoom();
                case 5 -> updateGuest();
                case 6 -> updateReservation();
                case 7 -> deleteRoom();
                case 8 -> deleteGuest();
                case 9 -> deleteReservation();
                case 10 -> displayRooms();
                case 11 -> displayGuests();
                case 12 -> displayReservations();
                case 0 -> {
                    System.out.println("Exiting system. Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    static void addRoom() {
        System.out.print("Enter Room ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        for (Room r : rooms)
            if (r.roomID == id) {
                System.out.println("Room ID already exists!");
                return;
            }

        System.out.print("Enter Room Type (Single/Double/Deluxe): ");
        String type = sc.nextLine();
        System.out.print("Enter Price per Night: ");
        double price = sc.nextDouble();

        rooms.add(new Room(id, type, price));
        System.out.println("Room added successfully!");
    }

    static void addGuest() {
        System.out.print("Enter Guest ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        for (Guest g : guests)
            if (g.guestID == id) {
                System.out.println("Guest ID already exists!");
                return;
            }

        System.out.print("Enter Guest Name: ");
        String name = sc.nextLine();

        guests.add(new Guest(id, name));
        System.out.println("Guest added successfully!");
    }
   static void addReservation() {
    System.out.print("Enter Reservation ID: ");
    int reservationID = sc.nextInt();
    System.out.print("Enter Guest ID: ");
    int guestID = sc.nextInt();
    System.out.print("Enter Room ID: ");
    int roomID = sc.nextInt();
    sc.nextLine(); // consume leftover newline
    System.out.print("Enter Check-in Date (yyyy-mm-dd): ");
    String checkIn = sc.nextLine();
    System.out.print("Enter Check-out Date (yyyy-mm-dd): ");
    String checkOut = sc.nextLine();
    System.out.print("Enter Priority (2=VIP, 1=Regular): ");
    int priority = sc.nextInt();

    // Validate Guest ID and Room ID
    boolean guestExists = false;
    boolean roomExists = false;

    for (Guest g : guests) {
        if (g.guestID == guestID) {
            guestExists = true;
            break;
        }
    }

    for (Room r : rooms) {
        if (r.roomID == roomID) {
            roomExists = true;
            break;
        }
    }

    if (!guestExists || !roomExists) {
        System.out.println("Invalid Guest ID or Room ID!");
        return;
    }

    // Add reservation
    reservations.add(new Reservation(reservationID, guestID, roomID, checkIn, checkOut, priority));
    System.out.println("Reservation added successfully!");
}




    

    static void updateRoom() {
        System.out.print("Enter Room ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();
        for (Room r : rooms) {
            if (r.roomID == id) {
                System.out.print("Enter new Type: ");
                r.type = sc.nextLine();
                System.out.print("Enter new Price: ");
                r.pricePerNight = sc.nextDouble();
                System.out.println("Room updated successfully!");
                return;
            }
        }
        System.out.println("Room not found!");
    }

    static void updateGuest() {
        System.out.print("Enter Guest ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();
        for (Guest g : guests) {
            if (g.guestID == id) {
                System.out.print("Enter new Name: ");
                g.name = sc.nextLine();
                System.out.println("Guest updated successfully!");
                return;
            }
        }
        System.out.println("Guest not found!");
    }

    static void updateReservation() {
        System.out.print("Enter Reservation ID to update: ");
        int rid = sc.nextInt();
        sc.nextLine();

        ArrayList<Reservation> temp = new ArrayList<>(reservations);
        for (Reservation r : temp) {
            if (r.reservationID == rid) {
                System.out.print("Enter new Check-in Date: ");
                r.checkInDate = sc.nextLine();
                System.out.print("Enter new Check-out Date: ");
                r.checkOutDate = sc.nextLine();
                System.out.print("Enter new Priority (2=VIP, 1=Regular): ");
                r.priority = sc.nextInt();
                reservations.removeIf(x -> x.reservationID == rid);
                reservations.add(r);
                System.out.println("Reservation updated successfully!");
                return;
            }
        }
        System.out.println("Reservation not found!");
    }

    static void deleteRoom() {
        System.out.print("Enter Room ID to delete: ");
        int id = sc.nextInt();
        if (rooms.removeIf(r -> r.roomID == id))
            System.out.println("Room deleted successfully!");
        else
            System.out.println("Room not found!");
    }

    static void deleteGuest() {
        System.out.print("Enter Guest ID to delete: ");
        int id = sc.nextInt();
        if (guests.removeIf(g -> g.guestID == id))
            System.out.println("Guest deleted successfully!");
        else
            System.out.println("Guest not found!");
    }

    static void deleteReservation() {
        System.out.print("Enter Reservation ID to delete: ");
        int rid = sc.nextInt();
        ArrayList<Reservation> temp = new ArrayList<>(reservations);
        boolean found = false;
        for (Reservation r : temp) {
            if (r.reservationID == rid) {
                reservations.remove(r);
                found = true;
                break;
            }
        }
        System.out.println(found ? "Reservation deleted successfully!" : "Reservation not found!");
    }

    static void displayRooms() {
        System.out.println("\nRoom ID Type Price");
        for (Room r : rooms) System.out.println(r);
    }

    static void displayGuests() {
        System.out.println("\nGuest ID Name");
        for (Guest g : guests) System.out.println(g);
    }

    static void displayReservations() {
        System.out.println("\nReservation ID Guest ID Room ID Check-In Check-Out Priority");
        for (Reservation r : reservations) System.out.println(r);
    }
} 




