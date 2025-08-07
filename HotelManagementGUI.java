import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

class Guest {
    int id;
    String name;
    int roomNumber;
    boolean checkedIn;

    public Guest(int id, String name, int roomNumber) {
        this.id = id;
        this.name = name;
        this.roomNumber = roomNumber;
        this.checkedIn = true;
    }

    public String getInfo() {
        return "ID: " + id + " | Name: " + name + " | Room: " + roomNumber + " | Status: " + (checkedIn ? "Checked In" : "Checked Out");
    }
}

public class HotelManagementGUI extends JFrame {
    private ArrayList<Guest> guests = new ArrayList<>();

    public HotelManagementGUI() {
        setTitle("Hotel Management System");
        setSize(400, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Buttons
        JButton addBtn = new JButton("Add New Guest");
        JButton viewBtn = new JButton("View All Guests");
        JButton checkOutBtn = new JButton("Check-Out Guest");
        JButton checkAvailBtn = new JButton("Check Room Availability");
        JButton deleteBtn = new JButton("Delete Guest Record");
        JButton exitBtn = new JButton("Exit");

        // Panel
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(6, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        panel.add(addBtn);
        panel.add(viewBtn);
        panel.add(checkOutBtn);
        panel.add(checkAvailBtn);
        panel.add(deleteBtn);
        panel.add(exitBtn);

        add(panel);

        // Button Listeners
        addBtn.addActionListener(e -> addGuest());
        viewBtn.addActionListener(e -> viewGuests());
        checkOutBtn.addActionListener(e -> checkOutGuest());
        checkAvailBtn.addActionListener(e -> checkAvailability());
        deleteBtn.addActionListener(e -> deleteGuest());
        exitBtn.addActionListener(e -> System.exit(0));
    }

    private void addGuest() {
        try {
            int id = Integer.parseInt(JOptionPane.showInputDialog(this, "Enter Guest ID:"));
            String name = JOptionPane.showInputDialog(this, "Enter Guest Name:");
            int roomNumber = Integer.parseInt(JOptionPane.showInputDialog(this, "Enter Room Number:"));

            for (Guest g : guests) {
                if (g.roomNumber == roomNumber && g.checkedIn) {
                    JOptionPane.showMessageDialog(this, "Room already occupied!");
                    return;
                }
            }

            guests.add(new Guest(id, name, roomNumber));
            JOptionPane.showMessageDialog(this, "Guest added and room booked successfully!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Invalid input!");
        }
    }

    private void viewGuests() {
        if (guests.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No guest records available.");
            return;
        }

        StringBuilder sb = new StringBuilder("--- Guest List ---\n");
        for (Guest g : guests) {
            sb.append(g.getInfo()).append("\n");
        }

        JOptionPane.showMessageDialog(this, sb.toString());
    }

    private void checkOutGuest() {
        try {
            int id = Integer.parseInt(JOptionPane.showInputDialog(this, "Enter Guest ID to check out:"));
            for (Guest g : guests) {
                if (g.id == id && g.checkedIn) {
                    g.checkedIn = false;
                    JOptionPane.showMessageDialog(this, "Guest checked out successfully.");
                    return;
                }
            }
            JOptionPane.showMessageDialog(this, "Guest not found or already checked out.");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Invalid input!");
        }
    }

    private void checkAvailability() {
        try {
            int room = Integer.parseInt(JOptionPane.showInputDialog(this, "Enter Room Number to check:"));
            for (Guest g : guests) {
                if (g.roomNumber == room && g.checkedIn) {
                    JOptionPane.showMessageDialog(this, "Room is currently occupied by: " + g.name);
                    return;
                }
            }
            JOptionPane.showMessageDialog(this, "Room is available.");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Invalid input!");
        }
    }

    private void deleteGuest() {
        try {
            int id = Integer.parseInt(JOptionPane.showInputDialog(this, "Enter Guest ID to delete:"));
            for (Guest g : guests) {
                if (g.id == id) {
                    guests.remove(g);
                    JOptionPane.showMessageDialog(this, "Guest record deleted successfully.");
                    return;
                }
            }
            JOptionPane.showMessageDialog(this, "Guest ID not found.");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Invalid input!");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new HotelManagementGUI().setVisible(true);
        });
    }
}
