package hospitalward;

import javax.swing.*;
import java.awt.*;

public class UpdatePatientFrame extends JFrame {
    public UpdatePatientFrame() {
        setTitle("Update Patient Info");
        setSize(600, 500);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(0, 1, 5, 5));

        JTextField roomField = new JTextField();
        JButton searchBtn = new JButton("Load Patient Info");

        JTextField name = new JTextField();
        JTextField age = new JTextField();
        JComboBox<String> doctorBox = new JComboBox<>(UserManager.doctors);
        JTextField complication = new JTextField();
        JTextArea notes = new JTextArea(3, 10);
        JButton updateBtn = new JButton("Update");

        panel.add(new JLabel("Enter Room Number:"));
        panel.add(roomField);
        panel.add(searchBtn);

        panel.add(new JLabel("Name:")); panel.add(name);
        panel.add(new JLabel("Age:")); panel.add(age);
        panel.add(new JLabel("Doctor:")); panel.add(doctorBox);
        panel.add(new JLabel("Complication:")); panel.add(complication);
        panel.add(new JLabel("Notes:")); panel.add(new JScrollPane(notes));
        panel.add(updateBtn);

        name.setEnabled(false);
        age.setEnabled(false);
        doctorBox.setEnabled(false);
        complication.setEnabled(false);
        notes.setEnabled(false);
        updateBtn.setEnabled(false);

        searchBtn.addActionListener(e -> {
            try {
                int room = Integer.parseInt(roomField.getText());
                Patient p = PatientManager.getPatientByRoom(room);
                if (p == null) {
                    JOptionPane.showMessageDialog(this, "No patient in that room.");
                    return;
                }
                name.setText(p.name);
                age.setText(String.valueOf(p.age));
                doctorBox.setSelectedItem(p.assignedDoctor);
                complication.setText(p.complication);
                notes.setText(p.doctorNotes);

                name.setEnabled(true);
                age.setEnabled(true);
                doctorBox.setEnabled(true);
                complication.setEnabled(true);
                notes.setEnabled(true);
                updateBtn.setEnabled(true);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid room number.");
            }
        });

        updateBtn.addActionListener(e -> {
            try {
                int room = Integer.parseInt(roomField.getText());
                Patient p = PatientManager.getPatientByRoom(room);
                if (p == null) return;

                p.name = name.getText();
                p.age = Integer.parseInt(age.getText());
                p.assignedDoctor = (String) doctorBox.getSelectedItem();
                p.complication = complication.getText();
                p.doctorNotes = notes.getText();

                JOptionPane.showMessageDialog(this, "Patient updated.");
                dispose();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid input.");
            }
        });

        add(panel);
        setVisible(true);
    }
}