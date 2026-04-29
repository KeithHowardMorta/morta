package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Config {

    // SQLite file will be created in the project root folder automatically.
    private static final String URL = "jdbc:sqlite:laundry.db";

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("org.sqlite.JDBC");
            return DriverManager.getConnection(URL);
        } catch (ClassNotFoundException e) {
            throw new SQLException("SQLite Driver not found: " + e.getMessage());
        }
    }

    public static void log(int userId, String userName, String role,
                           String action, String details, String status) {
        String sql = "INSERT INTO audit_logs (user_id, user_name, role, action, details, status) " +
                     "VALUES (?,?,?,?,?,?)";
        try (Connection c = getConnection();
             java.sql.PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setString(2, userName);
            ps.setString(3, role);
            ps.setString(4, action);
            ps.setString(5, details);
            ps.setString(6, status);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Audit log error: " + e.getMessage());
        }
    }
}