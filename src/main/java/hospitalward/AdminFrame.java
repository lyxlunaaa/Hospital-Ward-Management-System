package hospitalward;

import javax.swing.*;
import java.awt.*;

public class AdminFrame extends JFrame {
    public AdminFrame() {
        setTitle("Admin Panel");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(0, 1, 10, 10));

        JButton addBtn = new JButton("Add Patient");
        JButton viewBtn = new JButton("View All Patients");
        JButton searchBtn = new JButton("Search Patient");
        JButton updateBtn = new JButton("Update Patient Info");
        JButton roomStatusBtn = new JButton("Check Room Status");
        JButton logoutBtn = new JButton("Logout");

        add(addBtn);
        add(viewBtn);
        add(searchBtn);
        add(updateBtn);
        add(roomStatusBtn); 
        add(logoutBtn);

        addBtn.addActionListener(e -> new AddPatientFrame());
        viewBtn.addActionListener(e -> new ViewAllPatientsFrame());
        searchBtn.addActionListener(e -> new SearchPatientFrame());
        updateBtn.addActionListener(e -> new UpdatePatientFrame());
        roomStatusBtn.addActionListener(e -> new RoomStatusFrame());
        logoutBtn.addActionListener(e -> {
            dispose();
            new LoginFrame();
        });

        setVisible(true);
    }
}
