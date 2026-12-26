import java.sql.*;
import java.util.*;

/** PreparedStatement CRUD for patients. */
public class PatientDAO {
    public int create(String name, String email, String phone, String blood, String ward) throws SQLException {
        String sql = "INSERT INTO patients(name,email,phone,blood_group,ward_type) VALUES(?,?,?,?,?)";
        try (Connection c = Database.connect(); PreparedStatement p = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            p.setString(1,name); p.setString(2,email); p.setString(3,phone); p.setString(4,blood); p.setString(5,ward);
            p.executeUpdate(); try (ResultSet k = p.getGeneratedKeys()) { return k.next() ? k.getInt(1) : -1; }
        }
    }
    public List<String> readAll() throws SQLException {
        List<String> rows = new ArrayList<>();
        try (Connection c = Database.connect(); Statement s = c.createStatement(); ResultSet r = s.executeQuery("SELECT id,name,email,phone,blood_group,ward_type FROM patients ORDER BY id")) {
            while (r.next()) rows.add(r.getInt("id") + " | " + r.getString("name") + " | " + r.getString("email") + " | " + r.getString("phone") + " | " + r.getString("blood_group") + " | " + r.getString("ward_type"));
        } return rows;
    }
    public boolean update(int id, String name, String email, String phone, String blood, String ward) throws SQLException {
        try (Connection c = Database.connect(); PreparedStatement p = c.prepareStatement("UPDATE patients SET name=?,email=?,phone=?,blood_group=?,ward_type=? WHERE id=?")) {
            p.setString(1,name); p.setString(2,email); p.setString(3,phone); p.setString(4,blood); p.setString(5,ward); p.setInt(6,id); return p.executeUpdate() > 0;
        }
    }
    public boolean delete(int id) throws SQLException {
        try (Connection c = Database.connect(); PreparedStatement p = c.prepareStatement("DELETE FROM patients WHERE id=?")) { p.setInt(1,id); return p.executeUpdate() > 0; }
    }
}
