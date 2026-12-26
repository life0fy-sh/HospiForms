import javax.swing.*;
import java.awt.*;

public class Patient {
        Patient(){
        JFrame frame = new JFrame("Patient Registration");
        frame.setSize(500, 700);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLayout(null);

        JLabel idLabel = new JLabel("Patient ID (update/delete):");
        idLabel.setBounds(50, 340, 170, 30);
        frame.add(idLabel);
        JTextField idField = new JTextField();
        idField.setBounds(220, 340, 160, 30);
        frame.add(idField);

        // Label
        JLabel title = new JLabel("Patient Registration");
        title.setFont(new Font("Arial", Font.BOLD, 25));
        title.setBounds(100, 30, 300, 40);
        frame.add(title);

        // For name
        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(50, 100, 100, 30);
        frame.add(nameLabel);

        JTextField nameField = new JTextField();
        nameField.setBounds(180, 100, 200, 30);
        frame.add(nameField);

        // For email
        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setBounds(50, 150, 100, 30);
        frame.add(emailLabel);

        JTextField emailField = new JTextField();
        emailField.setBounds(180, 150, 200, 30);
        frame.add(emailField);

        // For phone
        JLabel phoneLabel = new JLabel("Phone Number:");
        phoneLabel.setBounds(50, 200, 120, 30);
        frame.add(phoneLabel);

        JTextField phoneField = new JTextField();
        phoneField.setBounds(180, 200, 200, 30);
        frame.add(phoneField);

        // For blood group
        JLabel bloodLabel = new JLabel("Blood Group:");
        bloodLabel.setBounds(50, 250, 100, 30);
        frame.add(bloodLabel);

        String[] group = {
                "B+",
                "AB-",
                "AB+",
                "O"
        };

        JComboBox<String> groupBox = new JComboBox<>(group);
        groupBox.setBounds(180, 250, 200, 30);
        frame.add(groupBox);

        // For ward type
        JLabel wardLabel = new JLabel("Ward Type:");
        wardLabel.setBounds(50, 300, 100, 30);
        frame.add(wardLabel);

        JTextField wardField = new JTextField();
        wardField.setBounds(180, 300, 200, 30);
        frame.add(wardField);

        // For register and reset
        JButton regiButton = new JButton("Register");
        regiButton.setBackground(Color.RED);
        regiButton.setBounds(50, 390, 120, 35);
        frame.add(regiButton);

        JButton resetButton = new JButton("Reset");
        resetButton.setBackground(Color.BLUE);
        resetButton.setBounds(185, 390, 100, 35);
        frame.add(resetButton);

        JButton listButton = new JButton("List Patients");
        listButton.setBounds(300, 390, 120, 35);
        frame.add(listButton);

        JButton updateButton = new JButton("Update");
        updateButton.setBounds(100, 440, 120, 35);
        frame.add(updateButton);
        JButton deleteButton = new JButton("Delete");
        deleteButton.setBounds(250, 440, 120, 35);
        frame.add(deleteButton);

        // Register Button Action
        regiButton.addActionListener(e -> {
            if (nameField.getText().trim().isEmpty()) { JOptionPane.showMessageDialog(frame, "Enter patient name."); return; }
            try {
                int id = new PatientDAO().create(nameField.getText().trim(), emailField.getText().trim(), phoneField.getText().trim(), String.valueOf(groupBox.getSelectedItem()), wardField.getText().trim());
                JOptionPane.showMessageDialog(frame, "Patient saved. ID: " + id);
            } catch (java.sql.SQLException ex) { JOptionPane.showMessageDialog(frame, "Database error: " + ex.getMessage()); }
        });

        listButton.addActionListener(e -> {
            try { java.util.List<String> rows = new PatientDAO().readAll(); JOptionPane.showMessageDialog(frame, rows.isEmpty() ? "No patients found." : String.join("\n", rows), "Patients (ID | Name | Email | Phone | Blood | Ward)", JOptionPane.INFORMATION_MESSAGE); }
            catch (java.sql.SQLException ex) { JOptionPane.showMessageDialog(frame, "Database error: " + ex.getMessage()); }
        });

        updateButton.addActionListener(e -> {
            try {
                int id = Integer.parseInt(idField.getText().trim());
                boolean updated = new PatientDAO().update(id, nameField.getText().trim(), emailField.getText().trim(), phoneField.getText().trim(), String.valueOf(groupBox.getSelectedItem()), wardField.getText().trim());
                JOptionPane.showMessageDialog(frame, updated ? "Patient updated." : "No patient found with that ID.");
            } catch (NumberFormatException ex) { JOptionPane.showMessageDialog(frame, "Enter a numeric patient ID."); }
            catch (java.sql.SQLException ex) { JOptionPane.showMessageDialog(frame, "Database error: " + ex.getMessage()); }
        });

        deleteButton.addActionListener(e -> {
            try {
                int id = Integer.parseInt(idField.getText().trim());
                boolean deleted = new PatientDAO().delete(id);
                JOptionPane.showMessageDialog(frame, deleted ? "Patient deleted." : "No patient found with that ID.");
            } catch (NumberFormatException ex) { JOptionPane.showMessageDialog(frame, "Enter a numeric patient ID."); }
            catch (java.sql.SQLException ex) { JOptionPane.showMessageDialog(frame, "Database error: " + ex.getMessage()); }
        });

        // Reset Button Action
        resetButton.addActionListener(e -> {
            nameField.setText("");
            emailField.setText("");
            phoneField.setText("");
            wardField.setText("");
            groupBox.setSelectedIndex(0);
        });

        frame.setVisible(true);
    }
}
