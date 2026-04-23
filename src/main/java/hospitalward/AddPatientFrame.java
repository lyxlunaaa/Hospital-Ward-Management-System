package hospitalward;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;

public class AddPatientFrame extends JFrame {
    public AddPatientFrame() {
        setTitle("Add Patient");
        setSize(600, 500);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(0, 1, 5, 5));

        JButton showRoomsBtn = new JButton("Show Room Status");

        JTextField name = new JTextField();
        JTextField age = new JTextField();
        JTextField roomField = new JTextField();
        JComboBox<String> doctorBox = new JComboBox<>(UserManager.doctors);
        JTextField complication = new JTextField();
        JTextArea notes = new JTextArea(3, 10);
        JButton submit = new JButton("Add Patient");

        panel.add(showRoomsBtn);
        panel.add(new JLabel("Name:")); panel.add(name);
        panel.add(new JLabel("Age:")); panel.add(age);
        panel.add(new JLabel("Room # (e.g., 101):")); panel.add(roomField);
        panel.add(new JLabel("Doctor:")); panel.add(doctorBox);
        panel.add(new JLabel("Complication:")); panel.add(complication);
        panel.add(new JLabel("Initial Notes:")); panel.add(new JScrollPane(notes));
        panel.add(submit);
        add(panel);
        setVisible(true);

        showRoomsBtn.addActionListener(e -> showRoomStatus());

        submit.addActionListener(e -> {
            try {
                int room = Integer.parseInt(roomField.getText());
                if (PatientManager.isRoomOccupied(room)) {
                    JOptionPane.showMessageDialog(this, "Room is already occupied.");
                    return;
                }
                String ward = (room / 100 == 1) ? "Ward A" : "Ward B";
                int floor = room / 100;
                Patient p = new Patient(name.getText(), Integer.parseInt(age.getText()), ward, floor, room,
                        (String) doctorBox.getSelectedItem(), notes.getText(), complication.getText());
                PatientManager.addPatient(p);
                JOptionPane.showMessageDialog(this, "Patient added successfully.");
                dispose();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid input. Please check the fields.");
            }
        });
    }

    private void showRoomStatus() {
        StringBuilder sb = new StringBuilder();
        HashMap<Integer, Patient> roomMap = new HashMap<>();
        for (Patient p : PatientManager.patients) {
            roomMap.put(p.roomNumber, p);
        }

        for (int room = 101; room <= 110; room++) {
            if (roomMap.containsKey(room)) {
                sb.append(String.format("Room %d - Occupied by %s\n", room, roomMap.get(room).name));
            } else {
                sb.append(String.format("Room %d - Available\n", room));
            }
        }
        for (int room = 201; room <= 210; room++) {
            if (roomMap.containsKey(room)) {
                sb.append(String.format("Room %d - Occupied by %s\n", room, roomMap.get(room).name));
            } else {
                sb.append(String.format("Room %d - Available\n", room));
            }
        }

        JTextArea area = new JTextArea(sb.toString());
        area.setEditable(false);
        JScrollPane scroll = new JScrollPane(area);
        scroll.setPreferredSize(new Dimension(400, 300));
        JOptionPane.showMessageDialog(this, scroll, "Room Status", JOptionPane.INFORMATION_MESSAGE);
    }
}