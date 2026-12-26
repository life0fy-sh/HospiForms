import javax.swing.*;
import java.awt.*;

/** Doctor registration screen with Create, Read, Update and Delete actions. */
class Hospital {
    Hospital() {
        JFrame frame=new JFrame("Doctor Registration"); frame.setSize(560,570); frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); frame.setLayout(null); frame.setLocationRelativeTo(null);
        JLabel title=new JLabel("Doctor Registration",SwingConstants.CENTER); title.setFont(new Font("Arial",Font.BOLD,23)); title.setBounds(90,20,360,35); frame.add(title);
        JLabel[] labels={new JLabel("Doctor ID (update/delete):"),new JLabel("Doctor name:"),new JLabel("Department:"),new JLabel("Experience (years):"),new JLabel("Qualification:"),new JLabel("Consultation fee:")};
        JTextField[] fields=new JTextField[6];
        for(int i=0;i<labels.length;i++){int y=80+i*48; labels[i].setBounds(35,y,205,30);frame.add(labels[i]);fields[i]=new JTextField();fields[i].setBounds(245,y,250,30);frame.add(fields[i]);}
        JButton add=new JButton("Add"), update=new JButton("Update"), delete=new JButton("Delete"), list=new JButton("List Doctors"), reset=new JButton("Reset");
        JButton[] buttons={add,update,delete,list,reset}; for(int i=0;i<buttons.length;i++){buttons[i].setBounds(25+i*103,390,95,35);frame.add(buttons[i]);}
        DoctorDAO dao=new DoctorDAO();
        add.addActionListener(e->{try{int id=dao.create(fields[1].getText().trim(),fields[2].getText().trim(),Integer.parseInt(fields[3].getText().trim()),fields[4].getText().trim(),Double.parseDouble(fields[5].getText().trim()));JOptionPane.showMessageDialog(frame,"Doctor saved. ID: "+id);}catch(NumberFormatException ex){JOptionPane.showMessageDialog(frame,"Enter valid numeric experience and fee.");}catch(Exception ex){error(frame,ex);}});
        update.addActionListener(e->{try{boolean ok=dao.update(Integer.parseInt(fields[0].getText().trim()),fields[1].getText().trim(),fields[2].getText().trim(),Integer.parseInt(fields[3].getText().trim()),fields[4].getText().trim(),Double.parseDouble(fields[5].getText().trim()));JOptionPane.showMessageDialog(frame,ok?"Doctor updated.":"Doctor ID not found.");}catch(NumberFormatException ex){JOptionPane.showMessageDialog(frame,"Enter valid ID, experience and fee.");}catch(Exception ex){error(frame,ex);}});
        delete.addActionListener(e->{try{boolean ok=dao.delete(Integer.parseInt(fields[0].getText().trim()));JOptionPane.showMessageDialog(frame,ok?"Doctor deleted.":"Doctor ID not found.");}catch(NumberFormatException ex){JOptionPane.showMessageDialog(frame,"Enter a numeric doctor ID.");}catch(Exception ex){error(frame,ex);}});
        list.addActionListener(e->{try{java.util.List<String> rows=dao.readAll();JOptionPane.showMessageDialog(frame,rows.isEmpty()?"No doctors found.":String.join("\n",rows),"Doctors",JOptionPane.INFORMATION_MESSAGE);}catch(Exception ex){error(frame,ex);}});
        reset.addActionListener(e->{for(JTextField f:fields)f.setText("");});
        frame.setVisible(true);
    }
    private static void error(Component parent,Exception ex){JOptionPane.showMessageDialog(parent,"Database/input error: "+ex.getMessage());}
}
