package hospitalward;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class ViewAllPatientsFrame extends JFrame {
    public ViewAllPatientsFrame() {
        setTitle("All Patients");
        setSize(700, 500);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));

        refreshPatientList(mainPanel);

        JScrollPane scrollPane = new JScrollPane(mainPanel);
        add(scrollPane, BorderLayout.CENTER);

        setVisible(true);
    }

    private void refreshPatientList(JPanel panel) {
        panel.removeAll();
        List<Patient> patients = PatientManager.patients;
        if (patients.isEmpty()) {
            panel.add(new JLabel("No patients currently admitted."));
        } else {
            for (Patient p : patients) {
                JPanel card = new JPanel(new BorderLayout());
                JTextArea area = new JTextArea(p.details());
                area.setEditable(false);
                card.setBorder(BorderFactory.createTitledBorder("Room " + p.roomNumber));
                card.add(new JScrollPane(area), BorderLayout.CENTER);

                panel.add(card);
            }
        }
    }
}
