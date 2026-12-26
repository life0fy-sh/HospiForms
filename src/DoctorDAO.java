import java.sql.*;
import java.util.*;

/** JDBC CRUD for doctors. Listing uses Statement; writes use PreparedStatement. */
public class DoctorDAO {
    public int create(String name, String department, int experience, String qualification, double consultation) throws SQLException {
        String sql = "INSERT INTO doctors(name,department,experience,qualification,consultation) VALUES(?,?,?,?,?)";
        try (Connection c=Database.connect(); PreparedStatement p=c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            p.setString(1,name); p.setString(2,department); p.setInt(3,experience); p.setString(4,qualification); p.setDouble(5,consultation); p.executeUpdate();
            try (ResultSet k=p.getGeneratedKeys()) { return k.next()?k.getInt(1):-1; }
        }
    }
    public List<String> readAll() throws SQLException {
        List<String> rows=new ArrayList<>();
        try(Connection c=Database.connect(); Statement s=c.createStatement(); ResultSet r=s.executeQuery("SELECT id,name,department,experience,qualification,consultation FROM doctors ORDER BY id")) {
            while(r.next()) rows.add(r.getInt("id")+" | "+r.getString("name")+" | "+r.getString("department")+" | "+r.getInt("experience")+" yrs | "+r.getString("qualification")+" | "+r.getBigDecimal("consultation"));
        } return rows;
    }
    public boolean update(int id,String name,String department,int experience,String qualification,double consultation) throws SQLException {
        try(Connection c=Database.connect(); PreparedStatement p=c.prepareStatement("UPDATE doctors SET name=?,department=?,experience=?,qualification=?,consultation=? WHERE id=?")) {
            p.setString(1,name); p.setString(2,department); p.setInt(3,experience); p.setString(4,qualification); p.setDouble(5,consultation); p.setInt(6,id); return p.executeUpdate()>0;
        }
    }
    public boolean delete(int id) throws SQLException {
        try(Connection c=Database.connect(); PreparedStatement p=c.prepareStatement("DELETE FROM doctors WHERE id=?")) { p.setInt(1,id); return p.executeUpdate()>0; }
    }
}
