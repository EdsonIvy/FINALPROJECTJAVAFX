package application;

import java.sql.*;
import java.util.ArrayList;

/**
 * DatabaseManager
 * ----------------
 * Handles all MySQL database operations for inventory items.
 * The MySQL password can now be set at runtime for security.
 */
public class DatabaseManager {

    // MySQL connection info
    private static final String URL =
            "jdbc:mysql://localhost:3306/inventory_db?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static String PASSWORD = "";  // <-- password will be set at runtime

    /**
     * Sets the MySQL password dynamically.
     * Call this before attempting any DB connection.
     */
    public static void setPassword(String pwd) {
        PASSWORD = pwd;
    }

    /**
     * Connects to the MySQL database.
     */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    /**
     * Inserts a new inventory item into the database.
     */
    public static void addItem(InventoryItem item) throws SQLException {
        String sql = "INSERT INTO inventory_items (product_id, name, quantity, price, description) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, item.getProductId());
            stmt.setString(2, item.getName());
            stmt.setInt(3, item.getQuantity());
            stmt.setDouble(4, item.getPrice());
            stmt.setString(5, item.getDescription());

            stmt.executeUpdate();
        }
    }

    /**
     * Deletes an inventory item from the database.
     */
    public static void removeItem(String productId) throws SQLException {
        String sql = "DELETE FROM inventory_items WHERE product_id = ?";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, productId);
            stmt.executeUpdate();
        }
    }

    /**
     * Loads all inventory items from the database.
     */
    public static ArrayList<InventoryItem> getAllItems() throws SQLException {
        ArrayList<InventoryItem> items = new ArrayList<>();

        String sql = "SELECT * FROM inventory_items";

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                items.add(new InventoryItem(
                        rs.getString("product_id"),
                        rs.getString("name"),
                        rs.getInt("quantity"),
                        rs.getDouble("price"),
                        rs.getString("description")
                ));
            }
        }

        return items;
    }

    /**
     * Updates an inventory item in the database.
     */
    public static void updateItem(InventoryItem item) throws SQLException {
        String sql = "UPDATE inventory_items SET name = ?, quantity = ?, price = ?, description = ? WHERE product_id = ?";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, item.getName());
            stmt.setInt(2, item.getQuantity());
            stmt.setDouble(3, item.getPrice());
            stmt.setString(4, item.getDescription());
            stmt.setString(5, item.getProductId());

            stmt.executeUpdate();
        }
    }
}