package gui;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.*;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;

// Database connection
class DatabaseConnection {
    public static Connection getConnection() {
        String url = "jdbc:mysql://localhost:3306/restaurant_table_reservation_system"; 
        String user = "root"; 
        String password = ""; 
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(url, user, password);
            System.out.println("Connection successful");
        } catch (SQLException e) {
            System.out.println("Connection failed: " + e.getMessage());
        }

        return connection; 
    }

    public static void main(String[] args) {
        getConnection();
    }
}

// TableManager class
class TableManager {
    public static void addTable(String tableNumber, int capacity, String location, String status) {
        try {
            Connection connection = DatabaseConnection.getConnection();
            String sql = "INSERT INTO tables_table (table_number, capacity, location, status) VALUES (?, ?, ?, ?)";
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1, tableNumber);
            statement.setInt(2, capacity);
            statement.setString(3, location);
            statement.setString(4, status);
            statement.executeUpdate();
            connection.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static List<String[]> getAvailableTables(String reservationTime, int duration) {
        List<String[]> tables = new ArrayList<>();
        try {
            Connection connection = DatabaseConnection.getConnection();
            String sql = "SELECT * FROM tables_table WHERE status = 'Available' " +
                         "AND table_id NOT IN (SELECT table_id FROM reservations_table " +
                         "WHERE (reservation_time <= ? AND DATE_ADD(reservation_time, INTERVAL duration MINUTE) >= ?))";
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1, reservationTime);
            statement.setString(2, reservationTime);
            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                tables.add(new String[]{
                        resultSet.getString("table_number"),
                        String.valueOf(resultSet.getInt("capacity")),
                        resultSet.getString("location")
                });
            }
            connection.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return tables;
    }

    public static void updateTableDetails(int tableId, int capacity, String location, String status) {
        try {
            Connection connection = DatabaseConnection.getConnection();
            String sql = "UPDATE tables_table SET capacity = ?, location = ?, status = ? WHERE table_id = ?";
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setInt(1, capacity);
            statement.setString(2, location);
            statement.setString(3, status);
            statement.setInt(4, tableId);
            statement.executeUpdate();
            connection.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void deleteTable(int tableId) {
        try {
            Connection connection = DatabaseConnection.getConnection();
            String sql = "DELETE FROM tables_table WHERE table_id = ?";
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setInt(1, tableId);
            statement.executeUpdate();
            connection.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

// ReservationManager class
class ReservationManager {
    public static void addReservation(int tableId, int customerId, String reservationTime, int duration) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            Date date = sdf.parse(reservationTime);
            String formattedDate = sdf.format(date);
            
            Connection connection = DatabaseConnection.getConnection();
            String sql = "INSERT INTO reservations_table (table_id, customer_id, reservation_time, duration) VALUES (?, ?, ?, ?)";
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setInt(1, tableId);
            statement.setInt(2, customerId);
            statement.setString(3, formattedDate);
            statement.setInt(4, duration);
            statement.executeUpdate();
            connection.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static List<String[]> getReservations() {
        List<String[]> reservations = new ArrayList<>();
        try {
            Connection connection = DatabaseConnection.getConnection();
            String sql = "SELECT * FROM reservations_table";
            PreparedStatement statement = connection.prepareStatement(sql);
            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                reservations.add(new String[]{
                        String.valueOf(resultSet.getInt("reservation_id")),
                        String.valueOf(resultSet.getInt("table_id")),
                        String.valueOf(resultSet.getInt("customer_id")),
                        resultSet.getString("reservation_time"),
                        String.valueOf(resultSet.getInt("duration"))
                });
            }
            connection.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return reservations;
    }

    public static void cancelReservation(int reservationId) {
        try {
            Connection connection = DatabaseConnection.getConnection();
            String sql = "DELETE FROM reservations_table WHERE reservation_id = ?";
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setInt(1, reservationId);
            statement.executeUpdate();
            connection.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

// CustomerManager class
class CustomerManager {
    public static void addCustomer(String name, String phone, String email) {
        try {
            Connection connection = DatabaseConnection.getConnection();
            String sql = "INSERT INTO customers_table (name, phone, email) VALUES (?, ?, ?)";
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1, name);
            statement.setString(2, phone);
            statement.setString(3, email);
            statement.executeUpdate();
            connection.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void updateCustomer(int customerId, String name, String phone, String email) {
        try {
            Connection connection = DatabaseConnection.getConnection();
            String sql = "UPDATE customers_table SET name = ?, phone = ?, email = ? WHERE customer_id = ?";
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1, name);
            statement.setString(2, phone);
            statement.setString(3, email);
            statement.setInt(4, customerId);
            statement.executeUpdate();
            connection.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void deleteCustomer(int customerId) {
        try {
            Connection connection = DatabaseConnection.getConnection();
            String sql = "DELETE FROM customers_table WHERE customer_id = ?";
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setInt(1, customerId);
            statement.executeUpdate();
            connection.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static List<String[]> getCustomers() {
        List<String[]> customers = new ArrayList<>();
        try {
            Connection connection = DatabaseConnection.getConnection();
            String sql = "SELECT * FROM customers_table";
            PreparedStatement statement = connection.prepareStatement(sql);
            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                customers.add(new String[]{
                        String.valueOf(resultSet.getInt("customer_id")),
                        resultSet.getString("name"),
                        resultSet.getString("phone"),
                        resultSet.getString("email")
                });
            }
            connection.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return customers;
    }
}

// Main application class
public class MainWindow {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Restaurant Table Reservation System");
        frame.setSize(500, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.addTab("Table Management", createTableManagementPanel());
        tabbedPane.addTab("Reservation Management", createReservationManagementPanel());
        tabbedPane.addTab("Customer Management", createCustomerManagementPanel());

        frame.add(tabbedPane);
        frame.setVisible(true);
    }
private static JPanel createTableManagementPanel() {
    JPanel panel = new JPanel(new BorderLayout());
    JButton addButton = new JButton("Add Table");
    addButton.addActionListener(e -> showAddTableDialog());

    JButton editButton = new JButton("Edit Table");
    editButton.addActionListener(e -> showEditTableDialog());

    JButton deleteButton = new JButton("Delete Table");
    deleteButton.addActionListener(e -> {
        int tableId = Integer.parseInt(JOptionPane.showInputDialog("Enter Table ID to delete:"));
        TableManager.deleteTable(tableId);
        JOptionPane.showMessageDialog(null, "Table deleted successfully.");
    });

    JButton viewButton = new JButton("View Available Tables");
    viewButton.addActionListener(e -> {
        String time = JOptionPane.showInputDialog("Enter reservation time (yyyy-MM-dd HH:mm:ss):");
        int duration = Integer.parseInt(JOptionPane.showInputDialog("Enter duration in minutes:"));
        List<String[]> availableTables = TableManager.getAvailableTables(time, duration);
        
        StringBuilder message = new StringBuilder("Available Tables:\n");
        for (String[] table : availableTables) {
            message.append("Table Number: ").append(table[0])
                   .append(", Capacity: ").append(table[1])
                   .append(", Location: ").append(table[2]).append("\n");
        }
        JOptionPane.showMessageDialog(null, message.toString());
    });

    JPanel topPanel = new JPanel();
    topPanel.add(addButton);
    topPanel.add(editButton);
    topPanel.add(deleteButton);
    topPanel.add(viewButton);

    panel.add(topPanel, BorderLayout.NORTH);
    JTable table = new JTable(); // Data model needed here
    JScrollPane scrollPane = new JScrollPane(table);
    panel.add(scrollPane, BorderLayout.CENTER);
    return panel;
}private static JPanel createReservationManagementPanel() {
    JPanel panel = new JPanel(new BorderLayout());
    JButton bookButton = new JButton("Book Table");
    bookButton.addActionListener(e -> showAddTableDialog());

    JButton cancelButton = new JButton("Cancel Reservation");
    cancelButton.addActionListener(e -> {
        int reservationId = Integer.parseInt(JOptionPane.showInputDialog("Enter Reservation ID to cancel:"));
        ReservationManager.cancelReservation(reservationId);
        JOptionPane.showMessageDialog(null, "Reservation canceled successfully.");
    });

    JButton viewButton = new JButton("View Reservations");
    viewButton.addActionListener(e -> {
        List<String[]> reservations = ReservationManager.getReservations();
        StringBuilder message = new StringBuilder("Reservations:\n");
        for (String[] reservation : reservations) {
            message.append("Reservation ID: ").append(reservation[0])
                   .append(", Table ID: ").append(reservation[1])
                   .append(", Customer ID: ").append(reservation[2])
                   .append(", Time: ").append(reservation[3])
                   .append(", Duration: ").append(reservation[4]).append(" minutes\n");
        }
        JOptionPane.showMessageDialog(null, message.toString());
    });

    JPanel topPanel = new JPanel();
    topPanel.add(bookButton);
    topPanel.add(cancelButton);
    topPanel.add(viewButton);

    panel.add(topPanel, BorderLayout.NORTH);
    JTable table = new JTable(); // Data model needed here
    JScrollPane scrollPane = new JScrollPane(table);
    panel.add(scrollPane, BorderLayout.CENTER);
    return panel;
}

private static JPanel createCustomerManagementPanel() {
    JPanel panel = new JPanel(new BorderLayout());
    
    JButton addButton = new JButton("Add Customer");
    addButton.addActionListener(e -> showAddCustomerDialog());

    JButton updateButton = new JButton("Update Customer");
    updateButton.addActionListener(e -> showUpdateCustomerDialog());

    JButton deleteButton = new JButton("Delete Customer");
    deleteButton.addActionListener(e -> showDeleteCustomerDialog());

    JButton viewButton = new JButton("View Customers");
    viewButton.addActionListener(e -> {
        List<String[]> customers = CustomerManager.getCustomers();
        StringBuilder message = new StringBuilder("Customers:\n");
        for (String[] customer : customers) {
            message.append("ID: ").append(customer[0])
                   .append(", Name: ").append(customer[1])
                   .append(", Phone: ").append(customer[2])
                   .append(", Email: ").append(customer[3]).append("\n");
        }
        JOptionPane.showMessageDialog(null, message.toString());
    });

    JPanel topPanel = new JPanel();
    topPanel.add(addButton);
    topPanel.add(updateButton);
    topPanel.add(deleteButton);
    topPanel.add(viewButton);

    panel.add(topPanel, BorderLayout.NORTH);
    JTable table = new JTable(); // Data model needed here
    JScrollPane scrollPane = new JScrollPane(table);
    panel.add(scrollPane, BorderLayout.CENTER);
    return panel;
}
private static void showAddTableDialog() {
    JDialog dialog = new JDialog();
    dialog.setTitle("Add Table");
    dialog.setSize(400, 300);

    JPanel panel = new JPanel(new GridLayout(4, 2));
    panel.add(new JLabel("Table Number:"));
    JTextField tableNumberField = new JTextField();
    panel.add(tableNumberField);

    panel.add(new JLabel("Capacity:"));
    JTextField capacityField = new JTextField();
    panel.add(capacityField);

    panel.add(new JLabel("Location:"));
    JTextField locationField = new JTextField();
    panel.add(locationField);

    panel.add(new JLabel("Status:"));
    JComboBox<String> statusBox = new JComboBox<>(new String[]{"Available", "Reserved"});
    panel.add(statusBox);

    JButton saveButton = new JButton("Save");
    saveButton.addActionListener(e -> {
        TableManager.addTable(tableNumberField.getText(), Integer.parseInt(capacityField.getText()), locationField.getText(), (String) statusBox.getSelectedItem());
        dialog.dispose();
    });

    dialog.add(panel, BorderLayout.CENTER);
    dialog.add(saveButton, BorderLayout.SOUTH);
    dialog.setVisible(true);
}

private static void showEditTableDialog() {
    JDialog dialog = new JDialog();
    dialog.setTitle("Edit Table");
    dialog.setSize(400, 300);

    JPanel panel = new JPanel(new GridLayout(5, 2));
    panel.add(new JLabel("Table ID:"));
    JTextField tableIdField = new JTextField();
    panel.add(tableIdField);

    panel.add(new JLabel("New Capacity:"));
    JTextField capacityField = new JTextField();
    panel.add(capacityField);

    panel.add(new JLabel("New Location:"));
    JTextField locationField = new JTextField();
    panel.add(locationField);

    panel.add(new JLabel("New Status:"));
    JComboBox<String> statusBox = new JComboBox<>(new String[]{"Available", "Reserved"});
    panel.add(statusBox);

    JButton updateButton = new JButton("Update");
    updateButton.addActionListener(e -> {
        TableManager.updateTableDetails(Integer.parseInt(tableIdField.getText()), 
                                         Integer.parseInt(capacityField.getText()), 
                                         locationField.getText(), 
                                         (String) statusBox.getSelectedItem());
        JOptionPane.showMessageDialog(dialog, "Table updated successfully.");
        dialog.dispose();
    });

    dialog.add(panel, BorderLayout.CENTER);
    dialog.add(updateButton, BorderLayout.SOUTH);
    dialog.setVisible(true);
}

private static void showAddCustomerDialog() {
    JDialog dialog = new JDialog();
    dialog.setTitle("Add Customer");
    dialog.setSize(400, 300);

    JPanel panel = new JPanel(new GridLayout(3, 2));
    panel.add(new JLabel("Name:"));
    JTextField nameField = new JTextField();
    panel.add(nameField);

    panel.add(new JLabel("Phone:"));
    JTextField phoneField = new JTextField();
    panel.add(phoneField);

    panel.add(new JLabel("Email:"));
    JTextField emailField = new JTextField();
    panel.add(emailField);

    JButton saveButton = new JButton("Save");
    saveButton.addActionListener(e -> {
        CustomerManager.addCustomer(nameField.getText(), phoneField.getText(), emailField.getText());
        dialog.dispose();
    });

    dialog.add(panel, BorderLayout.CENTER);
    dialog.add(saveButton, BorderLayout.SOUTH);
    dialog.setVisible(true);
}

private static void showUpdateCustomerDialog() {
    JDialog dialog = new JDialog();
    dialog.setTitle("Update Customer");
    dialog.setSize(400, 300);

    JPanel panel = new JPanel(new GridLayout(4, 2));
    panel.add(new JLabel("Customer ID:"));
    JTextField customerIdField = new JTextField();
    panel.add(customerIdField);

    panel.add(new JLabel("New Name:"));
    JTextField nameField = new JTextField();
    panel.add(nameField);

    panel.add(new JLabel("New Phone:"));
    JTextField phoneField = new JTextField();
    panel.add(phoneField);

    panel.add(new JLabel("New Email:"));
    JTextField emailField = new JTextField();
    panel.add(emailField);

    JButton updateButton = new JButton("Update");
    updateButton.addActionListener(e -> {
        CustomerManager.updateCustomer(Integer.parseInt(customerIdField.getText()), nameField.getText(), phoneField.getText(), emailField.getText());
        JOptionPane.showMessageDialog(dialog, "Customer updated successfully.");
        dialog.dispose();
    });

    dialog.add(panel, BorderLayout.CENTER);
    dialog.add(updateButton, BorderLayout.SOUTH);
    dialog.setVisible(true);
}

private static void showDeleteCustomerDialog() {
    JDialog dialog = new JDialog();
    dialog.setTitle("Delete Customer");
    dialog.setSize(300, 200);

    JPanel panel = new JPanel(new GridLayout(2, 2));
    panel.add(new JLabel("Customer ID:"));
    JTextField customerIdField = new JTextField();
    panel.add(customerIdField);

    JButton deleteButton = new JButton("Delete");
    deleteButton.addActionListener(e -> {
        CustomerManager.deleteCustomer(Integer.parseInt(customerIdField.getText()));
        JOptionPane.showMessageDialog(dialog, "Customer deleted successfully.");
        dialog.dispose();
    });

    dialog.add(panel, BorderLayout.CENTER);
    dialog.add(deleteButton, BorderLayout.SOUTH);
    dialog.setVisible(true);
}
}

