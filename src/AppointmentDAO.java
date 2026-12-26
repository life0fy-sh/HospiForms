import java.sql.*;
import java.util.*;

/** JDBC CRUD for appointments. Dates must use yyyy-MM-dd; times HH:mm or HH:mm:ss. */
public class AppointmentDAO {
    public int create(String department,String patient,String doctor,String date,String time,String room) throws SQLException {
        String sql="INSERT INTO appointments(department,patient_name,doctor_name,visit_date,visit_time,room_no) VALUES(?,?,?,?,?,?)";
        try(Connection c=Database.connect(); PreparedStatement p=c.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS)) {
            p.setString(1,department); p.setString(2,patient); p.setString(3,doctor); p.setDate(4,java.sql.Date.valueOf(date)); p.setTime(5,java.sql.Time.valueOf(time.length()==5?time+":00":time)); p.setString(6,room); p.executeUpdate();
            try(ResultSet k=p.getGeneratedKeys()){return k.next()?k.getInt(1):-1;}
        }
    }
    public List<String> readAll() throws SQLException {
        List<String> rows=new ArrayList<>();
        try(Connection c=Database.connect(); Statement s=c.createStatement(); ResultSet r=s.executeQuery("SELECT id,department,patient_name,doctor_name,visit_date,visit_time,room_no,status FROM appointments ORDER BY id")) {
            while(r.next()) rows.add(r.getInt("id")+" | "+r.getString("department")+" | "+r.getString("patient_name")+" | "+r.getString("doctor_name")+" | "+r.getDate("visit_date")+" "+r.getTime("visit_time")+" | Room "+r.getString("room_no")+" | "+r.getString("status"));
        } return rows;
    }
    public boolean update(int id,String department,String patient,String doctor,String date,String time,String room) throws SQLException {
        String sql="UPDATE appointments SET department=?,patient_name=?,doctor_name=?,visit_date=?,visit_time=?,room_no=? WHERE id=?";
        try(Connection c=Database.connect(); PreparedStatement p=c.prepareStatement(sql)) { p.setString(1,department);p.setString(2,patient);p.setString(3,doctor);p.setDate(4,java.sql.Date.valueOf(date));p.setTime(5,java.sql.Time.valueOf(time.length()==5?time+":00":time));p.setString(6,room);p.setInt(7,id);return p.executeUpdate()>0; }
    }
    public boolean setStatus(int id,String status) throws SQLException {
        try(Connection c=Database.connect(); PreparedStatement p=c.prepareStatement("UPDATE appointments SET status=? WHERE id=?")){p.setString(1,status);p.setInt(2,id);return p.executeUpdate()>0;}
    }
    public boolean delete(int id) throws SQLException {
        try(Connection c=Database.connect();PreparedStatement p=c.prepareStatement("DELETE FROM appointments WHERE id=?")){p.setInt(1,id);return p.executeUpdate()>0;}
    }
}
