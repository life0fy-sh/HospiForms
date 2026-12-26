import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;

/** Search and update appointment status by appointment ID. */
public class Appoint extends JFrame {
    private final JTextField idField=new JTextField();
    private final JLabel details=new JLabel("Search an appointment by ID.");
    private final AppointmentDAO dao=new AppointmentDAO();
    public Appoint(){
        super("Patient Appointments");setSize(700,420);setLayout(null);setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);setLocationRelativeTo(null);
        JLabel title=new JLabel("Patient Appointments");title.setFont(new Font("Serif",Font.BOLD,24));title.setForeground(Color.BLUE);title.setBounds(45,25,400,35);add(title);
        JLabel id=new JLabel("Appointment ID:");id.setBounds(45,90,120,30);add(id);idField.setBounds(170,90,220,30);add(idField);
        JButton search=new JButton("Search"),confirm=new JButton("Confirm"),reschedule=new JButton("Mark Rescheduled"),cancel=new JButton("Cancel Appointment"),list=new JButton("List All");
        search.setBounds(410,90,120,30);confirm.setBounds(35,260,140,35);reschedule.setBounds(190,260,160,35);cancel.setBounds(365,260,165,35);list.setBounds(535,90,100,30);
        for(JButton b:new JButton[]{search,confirm,reschedule,cancel,list})add(b);
        details.setBounds(45,145,600,85);details.setVerticalAlignment(SwingConstants.TOP);add(details);
        search.addActionListener(e->search());list.addActionListener(e->{try{java.util.List<String> rows=dao.readAll();JOptionPane.showMessageDialog(this,rows.isEmpty()?"No appointments found.":String.join("\n",rows),"Appointments",JOptionPane.INFORMATION_MESSAGE);}catch(SQLException ex){error(ex);}});
        confirm.addActionListener(e->status("Confirmed"));reschedule.addActionListener(e->status("Rescheduled"));cancel.addActionListener(e->status("Cancelled"));setVisible(true);
    }
    private int id() throws NumberFormatException{return Integer.parseInt(idField.getText().trim());}
    private void search(){try{String wanted=id()+" | ";String found=null;for(String row:dao.readAll())if(row.startsWith(wanted)){found=row;break;}details.setText(found==null?"Appointment ID not found.":"<html>"+found.replace(" | ","<br>")+"</html>");}catch(NumberFormatException ex){details.setText("Enter a numeric appointment ID.");}catch(SQLException ex){error(ex);}}
    private void status(String value){try{boolean ok=dao.setStatus(id(),value);details.setText(ok?"Appointment status: "+value:"Appointment ID not found.");}catch(NumberFormatException ex){details.setText("Enter a numeric appointment ID.");}catch(SQLException ex){error(ex);}}
    private void error(SQLException ex){JOptionPane.showMessageDialog(this,"Database error: "+ex.getMessage());}
}
