package hospitalward;

import javax.swing.*;
import java.awt.*;

public class DoctorFrame extends JFrame {
    public DoctorFrame(String doctorName) {
        setTitle("Doctor Panel - " + doctorName);
        setSize(600, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(0, 1));
        JComboBox<String> roomBox = new JComboBox<>();
        for (Patient p : PatientManager.getPatientsByDoctor(doctorName))
            roomBox.addItem(String.valueOf(p.roomNumber));

        JButton viewBtn = new JButton("View Patient Info");
        JButton logoutBtn = new JButton("Logout");

        panel.add(new JLabel("Select a Room:"));
        panel.add(roomBox);
        panel.add(viewBtn);
        panel.add(logoutBtn);
        add(panel);
        setVisible(true);

        viewBtn.addActionListener(e -> {
            if (roomBox.getSelectedItem() == null) {
                JOptionPane.showMessageDialog(this, "No room selected.");
                return;
            }
            int room = Integer.parseInt((String) roomBox.getSelectedItem());
            Patient p = PatientManager.getPatientByRoom(room);
            if (p == null) {
                JOptionPane.showMessageDialog(this, "Patient not found.");
                return;
            }
            p.logDoctorTimeIn();
            showPatientDetails(p, roomBox);
        });

        logoutBtn.addActionListener(e -> {
            dispose();
            new LoginFrame();
        });
    }

    private void showPatientDetails(Patient p, JComboBox<String> roomBox) {
        JFrame infoFrame = new JFrame("Patient Info - Room " + p.roomNumber);
        infoFrame.setSize(500, 400);
        infoFrame.setLayout(new BorderLayout());
        infoFrame.setLocationRelativeTo(null);

        JTextArea info = new JTextArea(p.details());
        info.setEditable(false);
        JScrollPane scroll = new JScrollPane(info);

        JButton noteBtn = new JButton("Add/Edit Notes");
        JButton dischargeBtn = new JButton("Discharge Patient");

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(noteBtn);
        buttonPanel.add(dischargeBtn);

        infoFrame.add(scroll, BorderLayout.CENTER);
        infoFrame.add(buttonPanel, BorderLayout.SOUTH);
        infoFrame.setVisible(true);

        noteBtn.addActionListener(e -> new DoctorNoteFrame(p));

        dischargeBtn.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(infoFrame,
                    "Are you sure you want to discharge this patient?",
                    "Confirm Discharge",
                    JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                PatientManager.deletePatient(p.roomNumber);
                roomBox.removeItem(String.valueOf(p.roomNumber));
                infoFrame.dispose();
                JOptionPane.showMessageDialog(null, "Patient discharged.");
            }
        });
    }
}