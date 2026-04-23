package hospitalward;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class SearchPatientFrame extends JFrame {
    public SearchPatientFrame() {
        setTitle("Search Patient by Name");
        setSize(600, 500);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JTextField nameField = new JTextField();
        JButton searchBtn = new JButton("Search");
        JTextArea resultArea = new JTextArea();
        resultArea.setEditable(false);

        JPanel inputPanel = new JPanel(new BorderLayout());
        inputPanel.add(new JLabel("Enter patient name:"), BorderLayout.NORTH);
        inputPanel.add(nameField, BorderLayout.CENTER);
        inputPanel.add(searchBtn, BorderLayout.SOUTH);

        add(inputPanel, BorderLayout.NORTH);
        add(new JScrollPane(resultArea), BorderLayout.CENTER);
        setVisible(true);

        searchBtn.addActionListener(e -> {
            String name = nameField.getText().trim().toLowerCase();
            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter a name.");
                return;
            }

            List<Patient> found = PatientManager.searchPatientsByName(name);
            resultArea.setText("");
            if (found.isEmpty()) {
                resultArea.setText("No patients found with that name.");
            } else {
                for (Patient p : found) {
                    resultArea.append(p.details() + "\n\n");
                }
            }
        });
    }
}
