import java.sql.*;

/** JDBC connection and schema setup for the Hospital Management Practical. */
public final class Database {
    // Edit these values to match your local MySQL installation.
    private static final String URL = "jdbc:mysql://localhost:3306/hospital_management";
    private static final String USER = "root";
    private static final String PASSWORD = "root";

    private Database() {}

    public static Connection connect() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void initialize() throws SQLException {
        try (Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/", USER, PASSWORD);
             Statement s = c.createStatement()) {
            s.executeUpdate("CREATE DATABASE IF NOT EXISTS hospital_management");
        }
        try (Connection c = connect(); Statement s = c.createStatement()) {
            s.executeUpdate("CREATE TABLE IF NOT EXISTS patients (id INT AUTO_INCREMENT PRIMARY KEY, name VARCHAR(100) NOT NULL, email VARCHAR(150), phone VARCHAR(30), blood_group VARCHAR(10), ward_type VARCHAR(60))");
            s.executeUpdate("CREATE TABLE IF NOT EXISTS doctors (id INT AUTO_INCREMENT PRIMARY KEY, name VARCHAR(100) NOT NULL, department VARCHAR(100), experience INT, qualification VARCHAR(120), consultation DECIMAL(10,2))");
            s.executeUpdate("CREATE TABLE IF NOT EXISTS appointments (id INT AUTO_INCREMENT PRIMARY KEY, department VARCHAR(100), patient_name VARCHAR(100), doctor_name VARCHAR(100), visit_date DATE, visit_time TIME, room_no VARCHAR(30), status VARCHAR(30) DEFAULT 'Scheduled')");
        }
    }
}
