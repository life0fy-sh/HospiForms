import javax.swing.*;
import java.awt.*;

/** Appointment schedule screen. Enter dates as yyyy-MM-dd and times as HH:mm. */
public class Schedule {
    Schedule(){
        JFrame frame=new JFrame("Appointment Schedule");frame.setSize(620,560);frame.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);frame.setLayout(null);frame.setLocationRelativeTo(null);
        JLabel title=new JLabel("Appointment Schedule",SwingConstants.CENTER);title.setFont(new Font("Arial",Font.BOLD,23));title.setBounds(100,20,400,35);frame.add(title);
        String[] labels={"Appointment ID (update/delete):","Patient name:","Department:","Doctor name:","Visit date (yyyy-MM-dd):","Visit time (HH:mm):","Room number:"};
        JTextField[] f=new JTextField[labels.length];for(int i=0;i<labels.length;i++){int y=70+i*42;JLabel l=new JLabel(labels[i]);l.setBounds(30,y,220,28);frame.add(l);f[i]=new JTextField();f[i].setBounds(250,y,300,28);frame.add(f[i]);}
        JButton save=new JButton("Schedule"),update=new JButton("Update"),delete=new JButton("Delete"),list=new JButton("List"),reset=new JButton("Reset");JButton[] bs={save,update,delete,list,reset};for(int i=0;i<bs.length;i++){bs[i].setBounds(18+i*116,380,105,34);frame.add(bs[i]);}
        AppointmentDAO dao=new AppointmentDAO();
        save.addActionListener(e->{try{int id=dao.create(f[2].getText().trim(),f[1].getText().trim(),f[3].getText().trim(),f[4].getText().trim(),f[5].getText().trim(),f[6].getText().trim());JOptionPane.showMessageDialog(frame,"Appointment scheduled. ID: "+id);}catch(Exception ex){error(frame,ex);}});
        update.addActionListener(e->{try{boolean ok=dao.update(Integer.parseInt(f[0].getText().trim()),f[2].getText().trim(),f[1].getText().trim(),f[3].getText().trim(),f[4].getText().trim(),f[5].getText().trim(),f[6].getText().trim());JOptionPane.showMessageDialog(frame,ok?"Appointment updated.":"Appointment ID not found.");}catch(Exception ex){error(frame,ex);}});
        delete.addActionListener(e->{try{boolean ok=dao.delete(Integer.parseInt(f[0].getText().trim()));JOptionPane.showMessageDialog(frame,ok?"Appointment deleted.":"Appointment ID not found.");}catch(Exception ex){error(frame,ex);}});
        list.addActionListener(e->{try{java.util.List<String> rows=dao.readAll();JOptionPane.showMessageDialog(frame,rows.isEmpty()?"No appointments found.":String.join("\n",rows),"Appointments",JOptionPane.INFORMATION_MESSAGE);}catch(Exception ex){error(frame,ex);}});
        reset.addActionListener(e->{for(JTextField field:f)field.setText("");});frame.setVisible(true);
    }
    private static void error(Component parent,Exception ex){JOptionPane.showMessageDialog(parent,"Check the ID/date/time and database connection. "+ex.getMessage());}
}
