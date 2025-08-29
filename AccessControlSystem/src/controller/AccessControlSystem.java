package controller;

import factory.UserFactory;
import model.*;

import java.io.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class AccessControlSystem {
    private final Map<String, User> users = new HashMap<>();
    private final List<Room> rooms = new ArrayList<>();

    public void addUser(String role, String name, String cardId) {
        SwipeCard card = new SwipeCard(cardId);
        User user = UserFactory.createUser(role, name, card);
        if (user != null) {
            users.put(cardId, user);
        }
    }

    public void addRoom(Room room) {
        rooms.add(room);
    }

    public Room findRoomByCode(String code) {
        for (Room room : rooms) {
            if (room.getFullRoomCode().equalsIgnoreCase(code)) {
                return room;
            }
        }
        return null;
    }

    public User findUserByCardId(String cardId) {
        return users.get(cardId);
    }

    public boolean simulateSwipe(String cardId, String roomCode) {
        User user = findUserByCardId(cardId);
        Room room = findRoomByCode(roomCode);
        LocalTime now = LocalTime.now();
        LocalDateTime dateTime = LocalDateTime.now();
        RoomState state = (room != null) ? room.getState() : RoomState.NORMAL;

        boolean granted = false;
        String role = "Unknown";

        if (user != null && room != null && user.getCard().isActive()) {
            granted = user.canAccess(room, state, now);
            role = user.getClass().getSimpleName();
        }

        writeLog(dateTime, user, room, granted, state, role);
        return granted;
    }

    private void writeLog(LocalDateTime timestamp, User user, Room room, boolean granted, RoomState state, String role) {
        String fileName = "room_access_log_" + LocalDate.now() + ".txt";
        try (PrintWriter out = new PrintWriter(new FileWriter(fileName, true))) {
            String timeStr = timestamp.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            String userStr = (user != null) ? user.getName() : "Unknown User";
            String cardId = (user != null) ? user.getCard().getCardId() : "Unknown Card";
            String roomCode = (room != null) ? room.getFullRoomCode() : "Unknown Room";
            String result = granted ? "ACCESS GRANTED" : "ACCESS DENIED";

            out.println(timeStr + " | " + userStr + " [" + cardId + "] | " +
                    roomCode + " | " + role + " | " + result + " | State: " + state);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public List<User> getAllUsers() {
        return new ArrayList<>(users.values());
    }

    public List<Room> getAllRooms() {
        return rooms;
    }

    public void changeRoomState(String roomCode, RoomState newState) {
        Room room = findRoomByCode(roomCode);
        if (room != null) {
            room.setState(newState);
        }
    }
}
