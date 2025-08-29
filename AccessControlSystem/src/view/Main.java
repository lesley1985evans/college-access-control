package view;

import controller.AccessControlSystem;
import model.Room;
import model.RoomState;
import model.RoomType;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        AccessControlSystem system = new AccessControlSystem();
        Scanner scanner = new Scanner(System.in);

        // Add test room
        Room room1 = new Room("KS", 2, 27, RoomType.TEACHING_ROOM);
        system.addRoom(room1);

        // Add test users
        system.addUser("student", "Alice", "SC001");
        system.addUser("staff", "Bob", "ST123");
        system.addUser("security", "Charlie", "SEC007");

        System.out.println("=== College Room Access Control System ===");
        boolean running = true;

        while (running) {
            System.out.println("\n1. Simulate Swipe\n2. Change Room State\n3. List Users\n4. Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter Card ID: ");
                    String cardId = scanner.nextLine();
                    System.out.print("Enter Room Code (e.g., KS227): ");
                    String roomCode = scanner.nextLine();

                    boolean granted = system.simulateSwipe(cardId, roomCode);
                    System.out.println(granted ? "ACCESS GRANTED" : "ACCESS DENIED");
                    break;

                case 2:
                    System.out.print("Enter Room Code to change state: ");
                    String rc = scanner.nextLine();
                    System.out.print("New State (NORMAL/EMERGENCY): ");
                    String newState = scanner.nextLine().toUpperCase();
                    RoomState rs = RoomState.valueOf(newState);
                    system.changeRoomState(rc, rs);
                    System.out.println("Room state updated.");
                    break;

                case 3:
                    System.out.println("--- Registered Users ---");
                    for (var u : system.getAllUsers()) {
                        System.out.println(u);
                    }
                    break;

                case 4:
                    running = false;
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }

        scanner.close();
    }
}
