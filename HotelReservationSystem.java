import java.util.*;

class Room {
    int roomNumber;
    String type;
    boolean isBooked;

    Room(int roomNumber, String type) {
        this.roomNumber = roomNumber;
        this.type = type;
        this.isBooked = false;
    }
}

public class HotelReservationSystem {
    static ArrayList<Room> rooms = new ArrayList<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Initialize rooms
        rooms.add(new Room(101, "Standard"));
        rooms.add(new Room(102, "Deluxe"));
        rooms.add(new Room(103, "Suite"));

        while (true) {
            System.out.println("\n1. View Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    viewRooms();
                    break;
                case 2:
                    bookRoom(sc);
                    break;
                case 3:
                    cancelBooking(sc);
                    break;
                case 4:
                    System.exit(0);
                default:
                    System.out.println("Invalid choice");
            }
        }
    }

    static void viewRooms() {
        for (Room r : rooms) {
            System.out.println("Room " + r.roomNumber + " (" + r.type + ") - " + 
                (r.isBooked ? "Booked" : "Available"));
        }
    }

    static void bookRoom(Scanner sc) {
        System.out.print("Enter room number: ");
        int num = sc.nextInt();

        for (Room r : rooms) {
            if (r.roomNumber == num) {
                if (!r.isBooked) {
                    r.isBooked = true;
                    System.out.println("Room booked successfully!");
                } else {
                    System.out.println("Room already booked.");
                }
                return;
            }
        }
        System.out.println("Room not found.");
    }

    static void cancelBooking(Scanner sc) {
        System.out.print("Enter room number: ");
        int num = sc.nextInt();

        for (Room r : rooms) {
            if (r.roomNumber == num) {
                if (r.isBooked) {
                    r.isBooked = false;
                    System.out.println("Booking cancelled.");
                } else {
                    System.out.println("Room was not booked.");
                }
                return;
            }
        }
        System.out.println("Room not found.");
    }
}