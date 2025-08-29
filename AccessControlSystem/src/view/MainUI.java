package view;

import controller.AccessControlSystem;
import factory.UserFactory;
import model.*;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.*;
import java.time.LocalDate;

public class MainUI extends JFrame {

    private final AccessControlSystem system = new AccessControlSystem();
    private final JTextArea outputArea = new JTextArea(10, 40);

    public MainUI() {
        setTitle("College Room Access Control System");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(700, 550);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JTabbedPane tabs = new JTabbedPane();
        tabs.setBackground(new Color(70, 130, 180));
        tabs.setForeground(Color.WHITE);

        tabs.addTab("Add User", createUserPanel());
        tabs.addTab("Add Room", createRoomPanel());
        tabs.addTab("Simulate Swipe", createSwipePanel());
        tabs.addTab("Room State", createRoomStatePanel());
        tabs.addTab("View Log", createLogViewer());
        tabs.addTab("Manage Users", createManageUsersPanel());
        tabs.addTab("Manage Rooms", createManageRoomsPanel());

        add(tabs, BorderLayout.CENTER);
        add(new JScrollPane(outputArea), BorderLayout.SOUTH);
    }

    private JPanel createUserPanel() {
        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));
        panel.setBackground(new Color(224, 255, 255));

        JTextField nameField = new JTextField();
        JTextField cardIdField = new JTextField();
        JComboBox<String> roleBox = new JComboBox<>(new String[]{
                "student", "staff", "security", "visitor", "cleaner", "manager", "emergency"});

        JButton addButton = new JButton("Add User");
        addButton.setBackground(new Color(70, 130, 180));
        addButton.setForeground(Color.WHITE);

        addButton.addActionListener(e -> {
            String name = nameField.getText().trim();
            String cardId = cardIdField.getText().trim();
            String role = (String) roleBox.getSelectedItem();

            if (!name.isEmpty() && !cardId.isEmpty()) {
                system.addUser(role, name, cardId);
                outputArea.append("User added: " + role + " " + name + " [" + cardId + "]\n");
                nameField.setText("");
                cardIdField.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "All fields required.");
            }
        });

        panel.add(new JLabel("Name:"));
        panel.add(nameField);
        panel.add(new JLabel("Card ID:"));
        panel.add(cardIdField);
        panel.add(new JLabel("Role:"));
        panel.add(roleBox);
        panel.add(new JLabel());
        panel.add(addButton);

        return panel;
    }

    private JPanel createRoomPanel() {
        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));
        panel.setBackground(new Color(245, 245, 220));

        JTextField buildingCodeField = new JTextField();
        JTextField floorField = new JTextField();
        JTextField numberField = new JTextField();
        JComboBox<RoomType> typeBox = new JComboBox<>(RoomType.values());

        JButton addButton = new JButton("Add Room");
        addButton.setBackground(new Color(70, 130, 180));
        addButton.setForeground(Color.WHITE);

        addButton.addActionListener(e -> {
            try {
                String code = buildingCodeField.getText().trim();
                int floor = Integer.parseInt(floorField.getText().trim());
                int number = Integer.parseInt(numberField.getText().trim());
                RoomType type = (RoomType) typeBox.getSelectedItem();

                Room room = new Room(code, floor, number, type);
                system.addRoom(room);

                outputArea.append("Room added: " + room + "\n");

                buildingCodeField.setText("");
                floorField.setText("");
                numberField.setText("");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid room input.");
            }
        });

        panel.add(new JLabel("Building Code (e.g., KS):"));
        panel.add(buildingCodeField);
        panel.add(new JLabel("Floor:"));
        panel.add(floorField);
        panel.add(new JLabel("Room Number:"));
        panel.add(numberField);
        panel.add(new JLabel("Room Type:"));
        panel.add(typeBox);
        panel.add(new JLabel());
        panel.add(addButton);

        return panel;
    }

    private JPanel createSwipePanel() {
        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));
        panel.setBackground(new Color(230, 230, 250));

        JComboBox<String> userDropdown = new JComboBox<>();
        JComboBox<String> roomDropdown = new JComboBox<>();
        JButton refreshButton = new JButton("Refresh Lists");
        JButton swipeButton = new JButton("Simulate Swipe");

        refreshButton.addActionListener(e -> {
            userDropdown.removeAllItems();
            for (User u : system.getAllUsers()) {
                userDropdown.addItem(u.getName() + " [" + u.getCard().getCardId() + "]");
            }

            roomDropdown.removeAllItems();
            for (Room r : system.getAllRooms()) {
                roomDropdown.addItem(r.getFullRoomCode() + " (" + r.getType() + ")");
            }
        });

        swipeButton.addActionListener(e -> {
            if (userDropdown.getSelectedItem() == null || roomDropdown.getSelectedItem() == null) {
                JOptionPane.showMessageDialog(this, "Please select a user and a room.");
                return;
            }

            String userItem = (String) userDropdown.getSelectedItem();
            String cardId = userItem.substring(userItem.indexOf("[") + 1, userItem.indexOf("]"));

            String roomItem = (String) roomDropdown.getSelectedItem();
            String roomCode = roomItem.substring(0, roomItem.indexOf(" ")).trim();

            boolean result = system.simulateSwipe(cardId, roomCode);
            String message = "Swipe by " + cardId + " to " + roomCode + ": " + (result ? "ACCESS GRANTED" : "ACCESS DENIED");

            outputArea.append(message + "\n");
            JOptionPane.showMessageDialog(this, message, "Swipe Result",
                    result ? JOptionPane.INFORMATION_MESSAGE : JOptionPane.WARNING_MESSAGE);
        });

        panel.add(new JLabel("User:"));
        panel.add(userDropdown);
        panel.add(new JLabel("Room:"));
        panel.add(roomDropdown);
        panel.add(refreshButton);
        panel.add(swipeButton);

        return panel;
    }

private JPanel createRoomStatePanel() {
    JPanel panel = new JPanel(new GridLayout(6, 2, 10, 10)); // increased rows
    panel.setBackground(new Color(255, 248, 220));

    JComboBox<String> roomDropdown = new JComboBox<>();
    JComboBox<RoomState> stateBox = new JComboBox<>(RoomState.values());
    JButton refreshButton = new JButton("Refresh Rooms");
    JButton changeButton = new JButton("Change Room State");

    JButton emergencyAllButton = new JButton("Set ALL Rooms to EMERGENCY");
    JButton normalAllButton = new JButton("Set ALL Rooms to NORMAL");

    // Refresh room list
    refreshButton.addActionListener(e -> {
        roomDropdown.removeAllItems();
        for (Room r : system.getAllRooms()) {
            roomDropdown.addItem(r.getFullRoomCode() + " (" + r.getType() + ") - " + r.getState());
        }
    });

    // Change single room state
    changeButton.addActionListener(e -> {
        if (roomDropdown.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Please select a room.");
            return;
        }
        String roomItem = (String) roomDropdown.getSelectedItem();
        String roomCode = roomItem.substring(0, roomItem.indexOf(" ")).trim();
        RoomState newState = (RoomState) stateBox.getSelectedItem();
        Room room = system.findRoomByCode(roomCode);

        if (room != null) {
            system.changeRoomState(roomCode, newState);
            outputArea.append("State of room " + roomCode + " set to " + newState + "\n");
        } else {
            JOptionPane.showMessageDialog(this, "Room not found.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    });

    // Set ALL to EMERGENCY
    emergencyAllButton.addActionListener(e -> {
        int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to set ALL rooms to EMERGENCY?",
            "Confirm Emergency Mode",
            JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            for (Room r : system.getAllRooms()) {
                system.changeRoomState(r.getFullRoomCode(), RoomState.EMERGENCY);
            }
            outputArea.append("🚨 All rooms set to EMERGENCY mode.\n");
        }
    });

    // Set ALL to NORMAL
    normalAllButton.addActionListener(e -> {
        int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to set ALL rooms back to NORMAL?",
            "Confirm Normal Mode",
            JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            for (Room r : system.getAllRooms()) {
                system.changeRoomState(r.getFullRoomCode(), RoomState.NORMAL);
            }
            outputArea.append("✅ All rooms reset to NORMAL state.\n");
        }
    });

    // Layout
    panel.add(new JLabel("Room:"));
    panel.add(roomDropdown);
    panel.add(new JLabel("New State:"));
    panel.add(stateBox);
    panel.add(refreshButton);
    panel.add(changeButton);
    panel.add(emergencyAllButton);
    panel.add(normalAllButton);

    return panel;
}

    private JPanel createLogViewer() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(250, 240, 230));
        JTextArea logArea = new JTextArea();
        logArea.setEditable(false);
        JButton loadButton = new JButton("Load Today’s Log");

        loadButton.addActionListener(e -> {
            logArea.setText("");
            File logFile = new File("room_access_log_" + LocalDate.now() + ".txt");

            if (logFile.exists()) {
                try (BufferedReader reader = new BufferedReader(new FileReader(logFile))) {
                    String line;
                    while ((line = reader.readLine()) != null) {
                        logArea.append(line + "\n");
                    }
                } catch (IOException ex) {
                    logArea.setText("Error reading log.");
                }
            } else {
                logArea.setText("No log found for today.");
            }
        });

        panel.add(new JScrollPane(logArea), BorderLayout.CENTER);
        panel.add(loadButton, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel createManageUsersPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        String[] columns = {"Name", "Card ID", "Role"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);

        JButton refreshButton = new JButton("Refresh List");
        JButton deleteButton = new JButton("Delete Selected");
        JComboBox<String> roleBox = new JComboBox<>(new String[]{
                "student", "staff", "security", "visitor", "cleaner", "manager", "emergency"});
        JButton updateRoleButton = new JButton("Update Role");

        refreshButton.addActionListener(e -> {
            model.setRowCount(0);
            for (User u : system.getAllUsers().stream()
                    .sorted((a, b) -> a.getName().compareToIgnoreCase(b.getName()))
                    .toList()) {
                model.addRow(new Object[]{u.getName(), u.getCard().getCardId(), u.getRoleName()});
            }
        });

        deleteButton.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                String cardId = (String) table.getValueAt(selectedRow, 1);
                system.getAllUsers().removeIf(u -> u.getCard().getCardId().equals(cardId));
                model.removeRow(selectedRow);
                outputArea.append("Deleted user with Card ID: " + cardId + "\n");
            }
        });

        updateRoleButton.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                String name = (String) table.getValueAt(selectedRow, 0);
                String cardId = (String) table.getValueAt(selectedRow, 1);
                String newRole = (String) roleBox.getSelectedItem();

                system.getAllUsers().removeIf(u -> u.getCard().getCardId().equals(cardId));
                SwipeCard card = new SwipeCard(cardId);
                User updatedUser = UserFactory.createUser(newRole, name, card);
                if (updatedUser != null) {
                    system.getAllUsers().add(updatedUser);
                    outputArea.append("✅ Updated role for " + name + " to " + newRole + "\n");
                    refreshButton.doClick();
                } else {
                    JOptionPane.showMessageDialog(this, "Invalid role.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(this, "Select a user to update.", "Warning", JOptionPane.WARNING_MESSAGE);
            }
        });

        JPanel controlPanel = new JPanel();
        controlPanel.add(refreshButton);
        controlPanel.add(deleteButton);
        controlPanel.add(new JLabel("New Role:"));
        controlPanel.add(roleBox);
        controlPanel.add(updateRoleButton);

        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(controlPanel, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel createManageRoomsPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        String[] columns = {"Room Code", "Type", "State"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);

        JButton refreshButton = new JButton("Refresh List");
        JButton deleteButton = new JButton("Delete Selected");
        JComboBox<RoomType> typeBox = new JComboBox<>(RoomType.values());
        JButton updateTypeButton = new JButton("Update Room Type");

        refreshButton.addActionListener(e -> {
            model.setRowCount(0);
            for (Room r : system.getAllRooms().stream()
                    .sorted((a, b) -> a.getFullRoomCode().compareToIgnoreCase(b.getFullRoomCode()))
                    .toList()) {
                model.addRow(new Object[]{r.getFullRoomCode(), r.getType().toString(), r.getState().toString()});
            }
        });

        deleteButton.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                String roomCode = (String) table.getValueAt(selectedRow, 0);
                system.getAllRooms().removeIf(r -> r.getFullRoomCode().equals(roomCode));
                model.removeRow(selectedRow);
                outputArea.append("Deleted room: " + roomCode + "\n");
            }
        });

        updateTypeButton.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                String roomCode = (String) table.getValueAt(selectedRow, 0);
                RoomType newType = (RoomType) typeBox.getSelectedItem();
                Room room = system.findRoomByCode(roomCode);

                if (room != null) {
                    room.setType(newType);
                    refreshButton.doClick();
                    outputArea.append("Updated type for room " + roomCode + " to " + newType + "\n");
                }
            }
        });

        JPanel controlPanel = new JPanel();
        controlPanel.add(refreshButton);
        controlPanel.add(deleteButton);
        controlPanel.add(new JLabel("New Type:"));
        controlPanel.add(typeBox);
        controlPanel.add(updateTypeButton);

        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(controlPanel, BorderLayout.SOUTH);

        return panel;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainUI().setVisible(true));
    }
}
